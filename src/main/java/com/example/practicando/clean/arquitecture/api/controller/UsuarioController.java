package com.example.practicando.clean.arquitecture.api.controller;

import com.example.practicando.clean.arquitecture.application.dto.CrearUsuarioRequest;
import com.example.practicando.clean.arquitecture.application.dto.UsuarioResponseDTO;
import com.example.practicando.clean.arquitecture.application.interfaces.CrearUsuarioCommand;
import com.example.practicando.clean.arquitecture.application.interfaces.CrearUsuarioUseCase;
import com.example.practicando.clean.arquitecture.application.interfaces.DesactivarUsuarioUseCase;
import com.example.practicando.clean.arquitecture.application.interfaces.ObtenerUsuarioPorIdUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RequestMapping("/api/usuarios")
@RestController
public class UsuarioController {

    private static final Logger log = LoggerFactory.getLogger(UsuarioController.class);

    private final DesactivarUsuarioUseCase desactivarUsuarioUseCase;

    private final ObtenerUsuarioPorIdUseCase obtenerUsuarioPorIdUseCase;

    private final CrearUsuarioUseCase crearUsuarioUseCase;

    public UsuarioController(DesactivarUsuarioUseCase desactivarUsuarioUseCase, ObtenerUsuarioPorIdUseCase obtenerUsuarioPorIdUseCase, CrearUsuarioUseCase crearUsuarioUseCase) {
        this.desactivarUsuarioUseCase = desactivarUsuarioUseCase;
        this.obtenerUsuarioPorIdUseCase = obtenerUsuarioPorIdUseCase;
        this.crearUsuarioUseCase = crearUsuarioUseCase;
    }


    @GetMapping("/{idUsuario}")
    public ResponseEntity<UsuarioResponseDTO> obtenerUsuarioPorId(@PathVariable Long idUsuario){
        Optional<UsuarioResponseDTO> dtoOpt = obtenerUsuarioPorIdUseCase.execute(idUsuario);

        return dtoOpt
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{idUsuario}")
    public ResponseEntity<Void> desactivarUsuario(@PathVariable Long id) {

        log.info("Iniciando petición DELETE /api/usuarios/{}", id);

        try {
            desactivarUsuarioUseCase.execute(id);

            log.info("Proceso exitoso: Usuario {} desactivado.", id);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            log.error("Error en DELETE /api/usuarios/{}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Void> crearUsuario(@RequestBody CrearUsuarioRequest request) {

        // 1. Traduce el DTO de API al "Command" de Aplicación
        CrearUsuarioCommand command = new CrearUsuarioCommand(
                request.correo(),
                request.password(),
                request.rol()
        );

        // 2. Llama al Caso de Uso
        Long nuevoId = crearUsuarioUseCase.execute(command);

        // 3. Devuelve una respuesta HTTP 201 Created
        return ResponseEntity
                .created(URI.create("/api/usuarios/" + nuevoId))
                .build();
    }
}
