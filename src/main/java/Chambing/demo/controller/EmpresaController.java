package Chambing.demo.controller;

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

import Chambing.demo.Model.Empresa;
import Chambing.demo.Model.EstadoPostulacion;
import Chambing.demo.Model.Propuesta;
import Chambing.demo.repository.EmpresaRepository;
import Chambing.demo.repository.EstadoPostulacionRepository;
import Chambing.demo.repository.PostulacionRepository;
import Chambing.demo.repository.PropuestaRepository;
@RestController
@RequestMapping("/empresa")
@CrossOrigin("*")
public class EmpresaController {

    @Autowired private EmpresaRepository empresaRepo;
    @Autowired private PropuestaRepository propuestaRepo;
    @Autowired private PostulacionRepository postulacionRepo;
    @Autowired private EstadoPostulacionRepository estadoPostRepo;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Empresa data) {

        Empresa e = empresaRepo.findByCorreo(data.getCorreo());
        if (e == null || !e.getContrasena().equals(data.getContrasena()))
            return ResponseEntity.status(401).body("Credenciales inválidas");

        return ResponseEntity.ok(e);
    }

    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody Empresa e) {

        if (empresaRepo.existsByCorreo(e.getCorreo()))
            return ResponseEntity.status(400).body("El correo ya está registrado");

        if (e.getContrasena().length() < 4)
            return ResponseEntity.badRequest().body("La contraseña debe tener mínimo 4 caracteres");

        return ResponseEntity.ok(empresaRepo.save(e));
    }

    
    @PutMapping("/{idEmpresa}")
    public ResponseEntity<?> actualizar(@PathVariable Integer idEmpresa, @RequestBody Empresa data) {

        return empresaRepo.findById(idEmpresa).map(emp -> {
            emp.setNombreEmpresa(data.getNombreEmpresa());
            emp.setCorreo(data.getCorreo());
            emp.setDireccion(data.getDireccion());
            return ResponseEntity.ok(empresaRepo.save(emp));
        }).orElse(ResponseEntity.notFound().build());
    }
    @PostMapping("/{idEmpresa}/propuestas")
    public ResponseEntity<?> crearPropuesta(
            @PathVariable Integer idEmpresa,
            @RequestBody Propuesta p
    ) {

        Empresa emp = empresaRepo.findById(idEmpresa).orElse(null);
        if (emp == null) return ResponseEntity.badRequest().body("Empresa no encontrada");

        p.setEmpresa(emp);
        return ResponseEntity.ok(propuestaRepo.save(p));
    }

    @PutMapping("/{idEmpresa}/propuestas/{idPropuesta}")
    public ResponseEntity<?> editarPropuesta(
            @PathVariable Integer idEmpresa,
            @PathVariable Integer idPropuesta,
            @RequestBody Propuesta nueva
    ) {

        return propuestaRepo.findById(idPropuesta).map(p -> {

            if (!p.getEmpresa().getIdEmpresa().equals(idEmpresa))
                return ResponseEntity.status(403).body("No puedes modificar propuestas que no son tuyas");

            p.setTitulo(nueva.getTitulo());
            p.setDescripcion(nueva.getDescripcion());
            p.setRequisitos(nueva.getRequisitos());
            p.setSalario(nueva.getSalario());
            p.setCategoria(nueva.getCategoria());
            p.setEstado(nueva.getEstado());

            return ResponseEntity.ok(propuestaRepo.save(p));

        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{idEmpresa}/propuestas/{idPropuesta}")
    public ResponseEntity<?> borrarPropuesta(
            @PathVariable Integer idEmpresa,
            @PathVariable Integer idPropuesta
    ) {
        return propuestaRepo.findById(idPropuesta).map(p -> {

            if (!p.getEmpresa().getIdEmpresa().equals(idEmpresa))
                return ResponseEntity.status(403).body("No puedes eliminar esta propuesta");

            propuestaRepo.delete(p);
            return ResponseEntity.ok("Propuesta eliminada");

        }).orElse(ResponseEntity.notFound().build());
    }


    @GetMapping("/{idEmpresa}/propuestas")
    public ResponseEntity<?> listarPropuestas(@PathVariable Integer idEmpresa) {
        return ResponseEntity.ok(propuestaRepo.findByEmpresa_IdEmpresa(idEmpresa));
    }


    @GetMapping("/{idEmpresa}/postulaciones/{idPropuesta}")
    public ResponseEntity<?> verPostulaciones(
            @PathVariable Integer idEmpresa,
            @PathVariable Integer idPropuesta
    ) {

        Propuesta p = propuestaRepo.findById(idPropuesta).orElse(null);

        if (p == null) return ResponseEntity.notFound().build();
        if (!p.getEmpresa().getIdEmpresa().equals(idEmpresa))
            return ResponseEntity.status(403).body("No puedes ver postulaciones de propuestas que no son tuyas");

        return ResponseEntity.ok(postulacionRepo.findByPropuesta_IdPropuesta(idPropuesta));
    }

    @PutMapping("/{idEmpresa}/postulaciones/{idPostulacion}")
    public ResponseEntity<?> cambiarEstado(
            @PathVariable Integer idEmpresa,
            @PathVariable Integer idPostulacion,
            @RequestBody EstadoPostulacion nuevo
    ) {

        return postulacionRepo.findById(idPostulacion).map(po -> {

            if (!po.getPropuesta().getEmpresa().getIdEmpresa().equals(idEmpresa))
                return ResponseEntity.status(403).body("No puedes modificar postulaciones que no te pertenecen");

            EstadoPostulacion estado = estadoPostRepo.findById(nuevo.getIdEstadoPost())
                    .orElse(null);

            if (estado == null)
                return ResponseEntity.badRequest().body("Estado no válido");

            po.setEstadoPostulacion(estado);
            return ResponseEntity.ok(postulacionRepo.save(po));

        }).orElse(ResponseEntity.notFound().build());
    }
}