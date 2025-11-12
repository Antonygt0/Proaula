package Chambing.demo.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Chambing.demo.Model.Postulacion;
import Chambing.demo.Model.Postulacion.EstadoPostulacion;
import Chambing.demo.Model.Propuesta;
import Chambing.demo.Model.Usuario;
import Chambing.demo.repository.PostulacionRepository;
import Chambing.demo.repository.PropuestaRepository;
import Chambing.demo.repository.UsuarioRepository;

@RestController
@RequestMapping("/postulaciones")
public class PostulacionController {

    private final PostulacionRepository postulacionRepo;
    private final UsuarioRepository usuarioRepo;
    private final PropuestaRepository propuestaRepo;

    public PostulacionController(
            PostulacionRepository postulacionRepo,
            UsuarioRepository usuarioRepo,
            PropuestaRepository propuestaRepo
    ) {
        this.postulacionRepo = postulacionRepo;
        this.usuarioRepo = usuarioRepo;
        this.propuestaRepo = propuestaRepo;
    }

    @GetMapping
    public List<Postulacion> getAll() {
        return postulacionRepo.findAll();
    }

    @PostMapping("/aplicar/{idUsuario}/{idPropuesta}")
public Postulacion aplicar(
        @PathVariable Integer idUsuario,
        @PathVariable Integer idPropuesta) {
    boolean existe = postulacionRepo
            .existsByUsuarioIdUsuarioAndPropuestaIdPropuesta(idUsuario, idPropuesta);

    if (existe) {
        return null;
    }

    Usuario usuario = usuarioRepo.findById(idUsuario).orElse(null);
    Propuesta propuesta = propuestaRepo.findById(idPropuesta).orElse(null);

    if (usuario == null || propuesta == null) {
        return null;
    }

    Postulacion po = new Postulacion();
    po.setUsuario(usuario);
    po.setPropuesta(propuesta);
    po.setEstado(EstadoPostulacion.Pendiente);
    po.setFechaPostulacion(LocalDateTime.now());

    return postulacionRepo.save(po);
}

    @PutMapping("/{id}/estado")
    public Postulacion actualizarEstado(
            @PathVariable Integer id,
            @RequestParam String estado
    ) {
        Postulacion po = postulacionRepo.findById(id).orElse(null);
        if (po == null) return null;

        po.setEstado(Postulacion.EstadoPostulacion.valueOf(estado));
        return postulacionRepo.save(po);
    }

    @PutMapping("/aceptar/{idPostulacion}")
public Postulacion aceptar(@PathVariable Integer idPostulacion) {

    Postulacion po = postulacionRepo.findById(idPostulacion).orElse(null);
    if (po == null) return null;

    po.setEstado(Postulacion.EstadoPostulacion.Aceptado);
    return postulacionRepo.save(po);
}

@PutMapping("/rechazar/{idPostulacion}")
public Postulacion rechazar(@PathVariable Integer idPostulacion) {

    Postulacion po = postulacionRepo.findById(idPostulacion).orElse(null);
    if (po == null) return null;

    po.setEstado(Postulacion.EstadoPostulacion.Rechazado);
    return postulacionRepo.save(po);
}

@DeleteMapping("/eliminar")
public String eliminarPostulacion(@RequestBody Map<String, Integer> body) {

    Integer idPostulacion = body.get("idPostulacion");

    if (idPostulacion == null) {
        return "Falta el idPostulacion";
    }

    Postulacion po = postulacionRepo.findById(idPostulacion).orElse(null);

    if (po == null) {
        return "No existe la postulación";
    }

    postulacionRepo.delete(po);

    return "Postulación eliminada correctamente";
}



}
