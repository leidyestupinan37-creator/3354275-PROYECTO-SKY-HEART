
package com.sena.skyheart.security;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.skyheart.models.auth.UsuarioAuth;
import com.sena.skyheart.models.auth.UsuarioAuthRol;
import com.sena.skyheart.repository.auth.UsuarioAuthRepository;

import lombok.RequiredArgsConstructor;

/**
 * Servicio que carga las credenciales y los roles del usuario
 * desde la base de datos para Spring Security.
 */
@Service
@RequiredArgsConstructor
public class DetallesUsuarioService implements UserDetailsService {

    private final UsuarioAuthRepository usuarioAuthRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        // 1. Buscar las credenciales por correo
        UsuarioAuth usuarioAuth = usuarioAuthRepository.findByUser(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Usuario no encontrado con el correo: " + username));

        // 2. Obtener únicamente los roles activos y no revocados
        List<SimpleGrantedAuthority> autoridades = usuarioAuth.getRoles()
                .stream()
                .filter(UsuarioAuthRol::isActivo)
                .filter(rol -> rol.getFechaRevocacion() == null)
                .map(UsuarioAuthRol::getRol)
                .map(rol -> rol.getNombre())
                .filter(nombre -> nombre != null && !nombre.isBlank())
                .map(nombre -> nombre.startsWith("ROLE_")
                        ? nombre
                        : "ROLE_" + nombre)
                .distinct()
                .map(SimpleGrantedAuthority::new)
                .toList();

        // 3. Verificar si la cuenta está bloqueada actualmente
        boolean bloqueado = usuarioAuth.getBloqueadoHasta() != null
                && usuarioAuth.getBloqueadoHasta().isAfter(LocalDateTime.now());

        // 4. Construir los datos que necesita Spring Security
        return User.builder()
                .username(usuarioAuth.getUser())
                .password(usuarioAuth.getPass())
                .authorities(autoridades)
                .disabled(!usuarioAuth.isHabilitado())
                .accountLocked(bloqueado)
                .accountExpired(false)
                .credentialsExpired(false)
                .build();
    }
}
