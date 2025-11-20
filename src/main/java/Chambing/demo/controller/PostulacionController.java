package Chambing.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Chambing.demo.Model.EstadoPostulacion;
import Chambing.demo.Model.Propuesta;
import Chambing.demo.repository.EstadoPostulacionRepository;
import Chambing.demo.repository.PostulacionRepository;
import Chambing.demo.repository.PropuestaRepository;

@RestController
@RequestMapping("/empresa/postulaciones")
@CrossOrigin("*")
public class PostulacionController {

    @Autowired private PostulacionRepository postulacionRepo;
    @Autowired private PropuestaRepository propuestaRepo;
    @Autowired private EstadoPostulacionRepository estadoRepo;

    @GetMapping("/{idPropuesta}")
    public ResponseEntity<?> listar(
            @RequestHeader("empresa-id") Integer idEmpresa,
            @PathVariable Integer idPropuesta
    ) {
        Propuesta p = propuestaRepo.findById(idPropuesta).orElse(null);
        if (p == null) return ResponseEntity.notFound().build();

        if (!p.getEmpresa().getIdEmpresa().equals(idEmpresa))
            return ResponseEntity.status(403).body("No puedes ver postulaciones de otra empresa");

        return ResponseEntity.ok(postulacionRepo.findByPropuesta_IdPropuesta(idPropuesta));
    }

    @PutMapping("/estado/{idPostulacion}")
    public ResponseEntity<?> cambiarEstado(
            @RequestHeader("empresa-id") Integer idEmpresa,
            @PathVariable Integer idPostulacion,
            @RequestBody EstadoPostulacion nuevoEstado
    ) {

        return postulacionRepo.findById(idPostulacion).map(po -> {

            if (!po.getPropuesta().getEmpresa().getIdEmpresa().equals(idEmpresa))
                return ResponseEntity.status(403).body("No puedes modificar postulaciones de otra empresa");

            EstadoPostulacion est = estadoRepo.findById(nuevoEstado.getIdEstadoPost()).orElse(null);
            po.setEstadoPostulacion(est);

            return ResponseEntity.ok(postulacionRepo.save(po));

        }).orElse(ResponseEntity.notFound().build());
    }
}
