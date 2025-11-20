package Chambing.demo.controller;


import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Chambing.demo.Model.EstadoPostulacion;
import Chambing.demo.Model.Postulacion;
import Chambing.demo.Model.Propuesta;
import Chambing.demo.Model.Usuario;
import Chambing.demo.repository.EmpresaRepository;
import Chambing.demo.repository.EstadoPostulacionRepository;
import Chambing.demo.repository.PostulacionRepository;
import Chambing.demo.repository.PropuestaRepository;
import Chambing.demo.repository.UsuarioRepository;

@RestController
@RequestMapping("/usuario")
@CrossOrigin("*")
public class UsuarioController {

    @Autowired private UsuarioRepository usuarioRepo;
    @Autowired private EmpresaRepository empresaRepo;
    @Autowired private PropuestaRepository propuestaRepo;
    @Autowired private PostulacionRepository postulacionRepo;
    @Autowired private EstadoPostulacionRepository estadoPostRepo;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario loginData) {

        Usuario u = usuarioRepo.findByEmail(loginData.getEmail());

        if (u == null || !u.getContrasena().equals(loginData.getContrasena()))
            return ResponseEntity.status(401).body("Credenciales inválidas");

        return ResponseEntity.ok(u);
    }


    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody Usuario u) {

        if (usuarioRepo.existsByEmail(u.getEmail()))
            return ResponseEntity.status(400).body("El email ya está registrado");

        if (u.getContrasena().length() < 4)
            return ResponseEntity.status(400).body("La contraseña debe tener mínimo 4 caracteres");

        return ResponseEntity.ok(usuarioRepo.save(u));
    }


    @PutMapping("/{idUsuario}")
    public ResponseEntity<?> actualizar(
            @PathVariable Integer idUsuario,
            @RequestBody Usuario nuevosDatos
    ) {

        return usuarioRepo.findById(idUsuario).map(u -> {

            u.setNombre(nuevosDatos.getNombre());
            u.setApellido(nuevosDatos.getApellido());
            u.setEdad(nuevosDatos.getEdad());
            u.setGenero(nuevosDatos.getGenero());
            u.setDireccion(nuevosDatos.getDireccion());

            return ResponseEntity.ok(usuarioRepo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{idUsuario}")
    public ResponseEntity<?> eliminar(@PathVariable Integer idUsuario) {

        if (!usuarioRepo.existsById(idUsuario))
            return ResponseEntity.notFound().build();

        usuarioRepo.deleteById(idUsuario);
        return ResponseEntity.ok("Usuario eliminado");
    }


    @GetMapping("/empresas")
    public ResponseEntity<?> listarEmpresas() {
        return ResponseEntity.ok(empresaRepo.findAll());
    }


    @GetMapping("/propuestas")
    public ResponseEntity<?> listarPropuestas() {
        return ResponseEntity.ok(propuestaRepo.findAllConDetalles());
    }

    @PostMapping("/aplicar/{idUsuario}/{idPropuesta}")
    public ResponseEntity<?> aplicar(
            @PathVariable Integer idUsuario,
            @PathVariable Integer idPropuesta
    ) {

        Usuario usuario = usuarioRepo.findById(idUsuario).orElse(null);
        Propuesta propuesta = propuestaRepo.findById(idPropuesta).orElse(null);

        if (usuario == null || propuesta == null)
            return ResponseEntity.badRequest().body("Usuario o propuesta no encontrados");

        if (postulacionRepo.existsByUsuario_IdUsuarioAndPropuesta_IdPropuesta(idUsuario, idPropuesta))
            return ResponseEntity.status(409)
                    .body("Ya aplicaste a esta propuesta anteriormente");

        EstadoPostulacion estadoPendiente = estadoPostRepo.findByEstado("Pendiente");

        Postulacion po = new Postulacion();
        po.setUsuario(usuario);
        po.setPropuesta(propuesta);
        po.setEstadoPostulacion(estadoPendiente);
        po.setFechaPostulacion(LocalDateTime.now());

        return ResponseEntity.ok(postulacionRepo.save(po));
    }


    @GetMapping("/postulaciones/{idUsuario}")
    public ResponseEntity<?> verMisPostulaciones(@PathVariable Integer idUsuario) {

        if (!usuarioRepo.existsById(idUsuario))
            return ResponseEntity.badRequest().body("Usuario no existe");

        return ResponseEntity.ok(postulacionRepo.findByUsuario_IdUsuario(idUsuario));
    }
}
