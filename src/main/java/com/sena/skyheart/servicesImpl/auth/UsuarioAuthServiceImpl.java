package com.sena.skyheart.servicesImpl.auth;

import com.sena.skyheart.dtos.auth.LoginRequestDto;
import com.sena.skyheart.dtos.auth.RegistroClienteDto;
import com.sena.skyheart.dtos.auth.UsuarioAuthCreateDto;
import com.sena.skyheart.dtos.auth.UsuarioAuthResponseDto;
import com.sena.skyheart.mappers.auth.UsuarioAuthMapper;
import com.sena.skyheart.models.auth.Rol;
import com.sena.skyheart.models.auth.UsuarioAuth;
import com.sena.skyheart.models.auth.UsuarioAuthRol;
import com.sena.skyheart.models.auth.UsuarioAuthRolId;
import com.sena.skyheart.models.usuarios.Usuario;
import com.sena.skyheart.repository.auth.UsuarioAuthRepository;
import com.sena.skyheart.repository.auth.UsuarioAuthRolRepository;
import com.sena.skyheart.repository.usuarios.RolRepository;
import com.sena.skyheart.repository.usuarios.UsuarioRepository;
import com.sena.skyheart.services.auth.UsuarioAuthService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UsuarioAuthServiceImpl implements UsuarioAuthService {

    private final UsuarioAuthRepository usuarioAuthRepository;
    private final UsuarioAuthRolRepository usuarioAuthRolRepository;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final UsuarioAuthMapper usuarioAuthMapper;
    private final PasswordEncoder passwordEncoder;

    // 1. Registrar usuario de autenticación
    @Override
    @Transactional
    public UsuarioAuthResponseDto guardar(UsuarioAuthCreateDto dto) {

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario con ID: " + dto.getUsuarioId()));

        if (usuarioAuthRepository.existsByUsuario_Id(dto.getUsuarioId())) {
            throw new IllegalArgumentException(
                    "El usuario ya tiene credenciales registradas");
        }

        if (usuarioAuthRepository.existsByUser(dto.getUser())) {
            throw new IllegalArgumentException(
                    "El nombre de usuario ya está registrado");
        }

        if (dto.getRoles() == null || dto.getRoles().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe asignar al menos un rol");
        }

        UsuarioAuth usuarioAuth = UsuarioAuth.builder()
                .usuario(usuario)
                .user(dto.getUser())
                .pass(passwordEncoder.encode(dto.getPass()))
                .habilitado(dto.getHabilitado() == null || dto.getHabilitado())
                .intentosFallidos(0)
                .build();

        Set<UsuarioAuthRol> relaciones = new HashSet<>();

        for (String nombreRol : dto.getRoles()) {

            String nombre = nombreRol.trim().toUpperCase(Locale.ROOT);

            Rol rol = rolRepository.findByNombre(nombre)
                    .orElseThrow(() -> new EntityNotFoundException(
                            "No se encontró el rol: " + nombre));

            UsuarioAuthRol relacion = new UsuarioAuthRol();

            relacion.setId(new UsuarioAuthRolId(
                    usuario.getId(),
                    rol.getId()
            ));

            relacion.setUsuarioAuth(usuarioAuth);
            relacion.setRol(rol);
            relacion.setActivo(true);
            relacion.setFechaAsignacion(LocalDateTime.now());

            relaciones.add(relacion);
        }

        usuarioAuth.setRoles(relaciones);

        UsuarioAuth guardado = usuarioAuthRepository.save(usuarioAuth);

        return usuarioAuthMapper.toResponseDto(guardado);
    }

    // Registrar cliente nuevo junto con su perfil de Usuario y rol ROLE_CLIENTE
    @Override
    @Transactional
    public UsuarioAuthResponseDto registrarCliente(RegistroClienteDto dto) {
        if (dto.getCorreo() == null || dto.getCorreo().isBlank()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new IllegalArgumentException("La contraseña es obligatoria");
        }

        String correoLimpio = dto.getCorreo().trim();
        if (usuarioAuthRepository.existsByUser(correoLimpio)) {
            throw new IllegalArgumentException("El usuario o correo ya está registrado");
        }

        String completo = dto.getNombreCompleto() != null ? dto.getNombreCompleto().trim() : "Cliente";
        String[] partes = completo.split("\\s+", 2);
        String nombre = partes[0];
        String apellido = partes.length > 1 ? partes[1] : "Usuario";

        String numIdeLimpio = dto.getNumeroDocumento() != null ? dto.getNumeroDocumento().trim() : "0";
        if (numIdeLimpio.length() > 10) {
            numIdeLimpio = numIdeLimpio.substring(0, 10);
        }

        String fechaNacLimpia = dto.getFechaNacimiento() != null ? dto.getFechaNacimiento().trim() : "";
        if (fechaNacLimpia.length() > 10) {
            fechaNacLimpia = fechaNacLimpia.substring(0, 10);
        }

        String telLimpio = dto.getCelular() != null ? dto.getCelular().replaceAll("\\s+", "").trim() : "0000000000";
        if (telLimpio.length() > 10) {
            telLimpio = telLimpio.substring(0, 10);
        }

        String dirLimpia = (dto.getDireccion() != null && !dto.getDireccion().isBlank())
                ? dto.getDireccion().trim()
                : "Por definir";
        if (dirLimpia.length() > 20) {
            dirLimpia = dirLimpia.substring(0, 20);
        }

        String barrioLimpio = (dto.getBarrio() != null && !dto.getBarrio().isBlank())
                ? dto.getBarrio().trim()
                : null;
        if (barrioLimpio != null && barrioLimpio.length() > 60) {
            barrioLimpio = barrioLimpio.substring(0, 60);
        }

        String localidadLimpia = (dto.getLocalidad() != null && !dto.getLocalidad().isBlank())
                ? dto.getLocalidad().trim()
                : null;
        if (localidadLimpia != null && localidadLimpia.length() > 60) {
            localidadLimpia = localidadLimpia.substring(0, 60);
        }

        String corrLimpio = correoLimpio.length() > 60 ? correoLimpio.substring(0, 60) : correoLimpio;
        String nomLimpio = nombre.length() > 60 ? nombre.substring(0, 60) : nombre;
        String apeLimpio = apellido.length() > 60 ? apellido.substring(0, 60) : apellido;

        String passwordHash = passwordEncoder.encode(dto.getPassword());

        Usuario usuario = Usuario.builder()
                .numIde(numIdeLimpio)
                .nom(nomLimpio)
                .ape(apeLimpio)
                .corr(corrLimpio)
                .dir(dirLimpia)
                .barrio(barrioLimpio)
                .localidad(localidadLimpia)
                .fechaNac(fechaNacLimpia)
                .tel(telLimpio)
                .contraseña(passwordHash)
                .build();

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        Rol rolCliente = rolRepository.findByNombre("ROLE_CLIENTE")
                .orElseThrow(() -> new EntityNotFoundException("No se encontró el rol: ROLE_CLIENTE"));

        UsuarioAuth usuarioAuth = UsuarioAuth.builder()
                .usuario(usuarioGuardado)
                .user(correoLimpio)
                .pass(passwordHash)
                .habilitado(true)
                .intentosFallidos(0)
                .build();

        UsuarioAuthRol relacion = new UsuarioAuthRol();
        relacion.setId(new UsuarioAuthRolId(usuarioGuardado.getId(), rolCliente.getId()));
        relacion.setUsuarioAuth(usuarioAuth);
        relacion.setRol(rolCliente);
        relacion.setActivo(true);
        relacion.setFechaAsignacion(LocalDateTime.now());

        usuarioAuth.setRoles(Set.of(relacion));

        UsuarioAuth guardado = usuarioAuthRepository.save(usuarioAuth);
        return usuarioAuthMapper.toResponseDto(guardado);
    }

    // 2. Listar todos los usuarios de autenticación
    @Override
    @Transactional(readOnly = true)
    public List<UsuarioAuthResponseDto> listarTodos() {
        return usuarioAuthRepository.findAll()
                .stream()
                .map(usuarioAuthMapper::toResponseDto)
                .toList();
    }

    // 3. Consultar usuario de autenticación por ID
    @Override
    @Transactional(readOnly = true)
    public UsuarioAuthResponseDto buscarPorId(Long id) {
        UsuarioAuth auth = usuarioAuthRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario de autenticación con ID: " + id));
        return usuarioAuthMapper.toResponseDto(auth);
    }

    // 4. Iniciar sesión
    @Override
    @Transactional
    public UsuarioAuthResponseDto login(LoginRequestDto request) {
        if (request == null || request.getUser() == null || request.getUser().isBlank()
                || request.getPass() == null || request.getPass().isBlank()) {
            throw new IllegalArgumentException("Debe ingresar usuario y contraseña");
        }

        String usuarioBuscado = request.getUser().trim();

        UsuarioAuth auth = usuarioAuthRepository.findByUser(usuarioBuscado)
                .orElseThrow(() -> new IllegalArgumentException("Credenciales inválidas"));

        if (!auth.isHabilitado()) {
            if (auth.getBloqueadoHasta() != null && LocalDateTime.now().isBefore(auth.getBloqueadoHasta())) {
                throw new IllegalStateException("Tu cuenta está bloqueada hasta " + auth.getBloqueadoHasta());
            }
            throw new IllegalStateException("Tu cuenta se encuentra deshabilitada");
        }

        if (!passwordEncoder.matches(request.getPass(), auth.getPass())) {
            int fallos = (auth.getIntentosFallidos() == null ? 0 : auth.getIntentosFallidos()) + 1;
            auth.setIntentosFallidos(fallos);
            if (fallos >= 5) {
                auth.setHabilitado(false);
                auth.setBloqueadoHasta(LocalDateTime.now().plusMinutes(15));
            }
            usuarioAuthRepository.save(auth);
            throw new IllegalArgumentException("Credenciales inválidas");
        }

        auth.setIntentosFallidos(0);
        auth.setBloqueadoHasta(null);
        usuarioAuthRepository.save(auth);

        return usuarioAuthMapper.toResponseDto(auth);
    }

    // 5. Eliminar usuario de autenticación
    @Override
    @Transactional
    public void eliminar(Long id) {

        UsuarioAuth usuarioAuth = usuarioAuthRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario de autenticación con ID: " + id));

        usuarioAuthRepository.delete(usuarioAuth);
    }
}