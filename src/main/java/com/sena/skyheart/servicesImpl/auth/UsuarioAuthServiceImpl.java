
package com.sena.skyheart.servicesImpl.auth;

import com.sena.skyheart.dtos.auth.LoginRequestDto;
import com.sena.skyheart.dtos.auth.RegistroClienteDto;
import com.sena.skyheart.dtos.auth.UsuarioAuthCreateDto;
import com.sena.skyheart.dtos.auth.UsuarioAuthResponseDto;
import com.sena.skyheart.mappers.auth.UsuarioAuthMapper;
import com.sena.skyheart.models.auth.CodigoRecuperacion;
import com.sena.skyheart.models.auth.Rol;
import com.sena.skyheart.models.auth.UsuarioAuth;
import com.sena.skyheart.models.auth.UsuarioAuthRol;
import com.sena.skyheart.models.auth.UsuarioAuthRolId;
import com.sena.skyheart.models.usuarios.Cliente;
import com.sena.skyheart.models.usuarios.Usuario;
import com.sena.skyheart.models.ubicaciones.Ciudad;
import com.sena.skyheart.models.ubicaciones.Direccion;
import com.sena.skyheart.repository.auth.CodigoRecuperacionRepository;
import com.sena.skyheart.repository.auth.UsuarioAuthRepository;
import com.sena.skyheart.repository.auth.UsuarioAuthRolRepository;
import com.sena.skyheart.repository.usuarios.RolRepository;
import com.sena.skyheart.repository.usuarios.UsuarioRepository;
import com.sena.skyheart.repository.usuarios.ClienteRepository;
import com.sena.skyheart.repository.usuarios.TipoClienteRepository;
import com.sena.skyheart.repository.ubicaciones.CiudadRepository;
import com.sena.skyheart.repository.ubicaciones.DireccionRepository;

import com.sena.skyheart.services.auth.UsuarioAuthService;
import com.sena.skyheart.services.email.EmailService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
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
    private final ClienteRepository clienteRepository;
    private final TipoClienteRepository tipoClienteRepository;
    private final CiudadRepository ciudadRepository;
    private final DireccionRepository direccionRepository;
    private final RolRepository rolRepository;
    private final UsuarioAuthMapper usuarioAuthMapper;
    private final PasswordEncoder passwordEncoder;

    // Dependencias para recuperar contraseña
    private final CodigoRecuperacionRepository codigoRecuperacionRepository;
    private final EmailService emailService;

    private final SecureRandom secureRandom = new SecureRandom();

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

            String nombreNormalizado = nombreRol.trim().toUpperCase(Locale.ROOT);

            final String nombre = nombreNormalizado.startsWith("ROLE_")
                    ? nombreNormalizado
                    : "ROLE_" + nombreNormalizado;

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

    // 2. Registrar cliente nuevo junto con su dirección y rol ROLE_CLIENTE
    @Override
    @Transactional
    public UsuarioAuthResponseDto registrarCliente(RegistroClienteDto dto) {

        if (dto.getCorreo() == null || dto.getCorreo().isBlank()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }

        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new IllegalArgumentException("La contraseña es obligatoria");
        }

        if (dto.getNombreCompleto() == null || dto.getNombreCompleto().isBlank()) {
            throw new IllegalArgumentException("El nombre completo es obligatorio");
        }

        if (dto.getNumeroDocumento() == null || dto.getNumeroDocumento().isBlank()) {
            throw new IllegalArgumentException("El número de documento es obligatorio");
        }

        if (dto.getFechaNacimiento() == null || dto.getFechaNacimiento().isBlank()) {
            throw new IllegalArgumentException("La fecha de nacimiento es obligatoria");
        }

        if (dto.getCelular() == null || dto.getCelular().isBlank()) {
            throw new IllegalArgumentException("El celular es obligatorio");
        }

        if (dto.getDireccion() == null || dto.getDireccion().isBlank()) {
            throw new IllegalArgumentException("La dirección exacta es obligatoria");
        }

        if (dto.getBarrio() == null || dto.getBarrio().isBlank()) {
            throw new IllegalArgumentException("El barrio es obligatorio");
        }

        if (dto.getCiudad() == null || dto.getCiudad().isBlank()) {
            throw new IllegalArgumentException("Debe seleccionar una ciudad");
        }

        String correoLimpio = dto.getCorreo().trim().toLowerCase(Locale.ROOT);

        if (correoLimpio.length() > 60) {
            throw new IllegalArgumentException("El correo no puede superar 60 caracteres");
        }

        if (usuarioAuthRepository.existsByUser(correoLimpio)) {
            throw new IllegalArgumentException("El usuario o correo ya está registrado");
        }

        String completo = dto.getNombreCompleto().trim();

        String[] partes = completo.split("\\s+", 2);
        String nombre = partes[0];
        String apellido = partes.length > 1 ? partes[1] : "Usuario";

        String numIdeLimpio = dto.getNumeroDocumento().trim();

        if (numIdeLimpio.length() > 10) {
            throw new IllegalArgumentException(
                    "El número de documento no puede superar 10 caracteres");
        }

        String fechaNacLimpia = dto.getFechaNacimiento().trim();

        if (fechaNacLimpia.length() > 10) {
            throw new IllegalArgumentException("La fecha de nacimiento no es válida");
        }

        String telLimpio = dto.getCelular().replaceAll("\\s+", "").trim();

        if (telLimpio.length() > 10) {
            throw new IllegalArgumentException(
                    "El celular no puede superar 10 caracteres");
        }

        String direccionExacta = dto.getDireccion().trim();

        if (direccionExacta.length() > 150) {
            throw new IllegalArgumentException(
                    "La dirección no puede superar 150 caracteres");
        }

        String barrioLimpio = dto.getBarrio().trim();

        if (barrioLimpio.length() > 80) {
            throw new IllegalArgumentException(
                    "El barrio no puede superar 80 caracteres");
        }

        String dirUsuario = direccionExacta.length() > 20
                ? direccionExacta.substring(0, 20)
                : direccionExacta;

        String nomLimpio = nombre.length() > 60
                ? nombre.substring(0, 60)
                : nombre;

        String apeLimpio = apellido.length() > 60
                ? apellido.substring(0, 60)
                : apellido;

        if (!tipoClienteRepository.existsById(1)) {
            throw new EntityNotFoundException(
                    "No se encontró el tipo de cliente REGULAR");
        }

        Ciudad ciudad = ciudadRepository.findById(dto.getCiudad().trim())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la ciudad seleccionada"));

        Rol rolCliente = rolRepository.findByNombre("ROLE_CLIENTE")
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el rol: ROLE_CLIENTE"));

        Cliente cliente = Cliente.builder()
                .numIde(numIdeLimpio)
                .nom(nomLimpio)
                .ape(apeLimpio)
                .corr(correoLimpio)
                .dir(dirUsuario)
                .fechaNac(fechaNacLimpia)
                .tel(telLimpio)
                .tipoCliente(1)
                .barrio(barrioLimpio)
                .build();

        Cliente clienteGuardado = clienteRepository.save(cliente);

        Direccion direccion = Direccion.builder()
                .direcExac(direccionExacta)
                .barrio(barrioLimpio)
                .ciudad(ciudad)
                .usuario(clienteGuardado)
                .build();

        direccionRepository.save(direccion);

        String passwordHash = passwordEncoder.encode(dto.getPassword());

        UsuarioAuth usuarioAuth = UsuarioAuth.builder()
                .usuario(clienteGuardado)
                .user(correoLimpio)
                .pass(passwordHash)
                .habilitado(true)
                .intentosFallidos(0)
                .build();

        UsuarioAuthRol relacion = new UsuarioAuthRol();

        relacion.setId(new UsuarioAuthRolId(
                clienteGuardado.getId(),
                rolCliente.getId()
        ));

        relacion.setUsuarioAuth(usuarioAuth);
        relacion.setRol(rolCliente);
        relacion.setActivo(true);
        relacion.setFechaAsignacion(LocalDateTime.now());

        usuarioAuth.setRoles(Set.of(relacion));

        UsuarioAuth guardado = usuarioAuthRepository.save(usuarioAuth);

        return usuarioAuthMapper.toResponseDto(guardado);
    }

    // 3. Listar todos los usuarios de autenticación
    @Override
    @Transactional(readOnly = true)
    public List<UsuarioAuthResponseDto> listarTodos() {

        return usuarioAuthRepository.findAll()
                .stream()
                .map(usuarioAuthMapper::toResponseDto)
                .toList();
    }

    // 4. Consultar usuario de autenticación por ID
    @Override
    @Transactional(readOnly = true)
    public UsuarioAuthResponseDto buscarPorId(Long id) {

        UsuarioAuth auth = usuarioAuthRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario de autenticación con ID: " + id));

        return usuarioAuthMapper.toResponseDto(auth);
    }

    // 5. Iniciar sesión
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

            if (auth.getBloqueadoHasta() != null
                    && LocalDateTime.now().isBefore(auth.getBloqueadoHasta())) {
                throw new IllegalStateException(
                        "Tu cuenta está bloqueada hasta " + auth.getBloqueadoHasta());
            }

            throw new IllegalStateException("Tu cuenta se encuentra deshabilitada");
        }

        if (!passwordEncoder.matches(request.getPass(), auth.getPass())) {

            int fallos = (auth.getIntentosFallidos() == null
                    ? 0
                    : auth.getIntentosFallidos()) + 1;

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

    // 6. Eliminar usuario de autenticación
    @Override
    @Transactional
    public void eliminar(Long id) {

        UsuarioAuth usuarioAuth = usuarioAuthRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario de autenticación con ID: " + id));

        usuarioAuthRepository.delete(usuarioAuth);
    }

    // 7. SOLICITAR RECUPERACIÓN DE CONTRASEÑA
    @Override
    @Transactional
    public void solicitarRecuperacion(String correo) {

        if (correo == null || correo.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar un correo");
        }

        String correoLimpio = correo.trim().toLowerCase(Locale.ROOT);

        UsuarioAuth auth = usuarioAuthRepository.findByUser(correoLimpio)
                .orElse(null);

        // No revelar si el correo está registrado
        if (auth == null) {
            return;
        }

        codigoRecuperacionRepository.deleteByUsuarioAuth_Id(auth.getId());

        String codigo = String.format(
                Locale.ROOT,
                "%06d",
                secureRandom.nextInt(1_000_000));

        CodigoRecuperacion recuperacion = CodigoRecuperacion.builder()
                .usuarioAuth(auth)
                .codigo(passwordEncoder.encode(codigo))
                .fechaCreacion(LocalDateTime.now())
                .fechaExpiracion(LocalDateTime.now().plusMinutes(10))
                .intentos(0)
                .utilizado(false)
                .build();

        codigoRecuperacionRepository.save(recuperacion);

        String asunto = "Recuperación de contraseña - Sky Heart";

        String mensaje = "Hola,\n\n"
                + "Recibimos una solicitud para recuperar tu contraseña de Sky Heart.\n\n"
                + "Tu código de verificación es: " + codigo + "\n\n"
                + "Este código tiene una duración de 10 minutos.\n"
                + "Si no solicitaste este cambio, puedes ignorar este mensaje.\n\n"
                + "Equipo Sky Heart.";

        try {
            emailService.enviarCorreo(correoLimpio, asunto, mensaje);
        } catch (RuntimeException e) {

            System.err.println("ERROR AL ENVIAR CORREO DE RECUPERACIÓN:");
            e.printStackTrace();

            throw new IllegalStateException(
                    "No fue posible enviar el correo de recuperación. Intenta nuevamente.",
                    e
            );
        }
    }

    // 8. VERIFICAR CÓDIGO DE RECUPERACIÓN
    @Override
    @Transactional(noRollbackFor = IllegalArgumentException.class)
    public void verificarCodigo(String correo, String codigo) {

        buscarCodigoValido(correo, codigo);
    }

    // 9. RESTABLECER CONTRASEÑA
    @Override
    @Transactional(noRollbackFor = IllegalArgumentException.class)
    public void restablecerPassword(
            String correo,
            String codigo,
            String nuevaPassword) {

        if (nuevaPassword == null || nuevaPassword.isBlank()) {
            throw new IllegalArgumentException(
                    "Debe ingresar una nueva contraseña");
        }

        if (nuevaPassword.length() < 6) {
            throw new IllegalArgumentException(
                    "La contraseña debe tener mínimo 6 caracteres");
        }

        UsuarioAuth auth = usuarioAuthRepository.findByUser(
                correo.trim().toLowerCase(Locale.ROOT))
                .orElseThrow(() -> new IllegalArgumentException(
                        "El código no es válido o ha expirado"));

        CodigoRecuperacion recuperacion =
                buscarCodigoValido(correo, codigo);

        auth.setPass(passwordEncoder.encode(nuevaPassword));
        auth.setIntentosFallidos(0);
        auth.setBloqueadoHasta(null);

        usuarioAuthRepository.save(auth);

        recuperacion.setUtilizado(true);
        codigoRecuperacionRepository.save(recuperacion);

        codigoRecuperacionRepository.deleteByUsuarioAuth_Id(auth.getId());
    }

    // 10. BUSCAR Y VALIDAR CÓDIGO
    private CodigoRecuperacion buscarCodigoValido(
            String correo,
            String codigo) {

        if (correo == null || correo.isBlank()
                || codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el correo y el código");
        }

        String correoLimpio = correo.trim().toLowerCase(Locale.ROOT);

        UsuarioAuth auth = usuarioAuthRepository.findByUser(correoLimpio)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El código no es válido o ha expirado"));

        CodigoRecuperacion recuperacion =
                codigoRecuperacionRepository
                        .findTopByUsuarioAuth_IdOrderByFechaCreacionDesc(auth.getId())
                        .orElseThrow(() -> new IllegalArgumentException(
                                "El código no es válido o ha expirado"));

        if (recuperacion.isUtilizado()) {
            throw new IllegalArgumentException(
                    "Este código ya fue utilizado");
        }

        if (LocalDateTime.now().isAfter(recuperacion.getFechaExpiracion())) {

            codigoRecuperacionRepository.delete(recuperacion);

            throw new IllegalArgumentException(
                    "El código ha expirado. Solicita uno nuevo");
        }

        if (recuperacion.getIntentos() >= 5) {

            codigoRecuperacionRepository.delete(recuperacion);

            throw new IllegalArgumentException(
                    "Superaste el número de intentos. Solicita un nuevo código");
        }

        if (!passwordEncoder.matches(codigo.trim(), recuperacion.getCodigo())) {

            recuperacion.setIntentos(recuperacion.getIntentos() + 1);

            codigoRecuperacionRepository.save(recuperacion);

            throw new IllegalArgumentException(
                    "El código ingresado es incorrecto");
        }

        return recuperacion;
    }
}
