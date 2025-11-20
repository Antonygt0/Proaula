package Chambing.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Chambing.demo.Model.Categoria;
import Chambing.demo.Model.Empresa;
import Chambing.demo.Model.EstadoPropuesta;
import Chambing.demo.Model.Propuesta;
import Chambing.demo.repository.CategoriaRepository;
import Chambing.demo.repository.EmpresaRepository;
import Chambing.demo.repository.EstadoPropuestaRepository;
import Chambing.demo.repository.PropuestaRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/empresa/propuestas")
@CrossOrigin("*")
public class PropuestaController {

    @Autowired private PropuestaRepository propuestaRepo;
    @Autowired private EmpresaRepository empresaRepo;
    @Autowired private EstadoPropuestaRepository estadoRepo;
    @Autowired private CategoriaRepository categoriaRepo;

    @PostMapping
    public ResponseEntity<?> crear(
            @RequestHeader("empresa-id") Integer idEmpresa,
            @Valid @RequestBody Propuesta p
    ) {
        Empresa emp = empresaRepo.findById(idEmpresa).orElse(null);
        if (emp == null) return ResponseEntity.status(401).body("Empresa inválida");

        p.setEmpresa(emp);
        p.setEstado(estadoRepo.findById(1).orElse(null)); 
        p.setCategoria(categoriaRepo.findById(p.getCategoria().getIdCategoria()).orElse(null));

        return ResponseEntity.ok(propuestaRepo.save(p));
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @RequestHeader("empresa-id") Integer idEmpresa,
            @PathVariable Integer id,
            @RequestBody Propuesta data
    ) {
        return propuestaRepo.findById(id).map(p -> {

            if (!p.getEmpresa().getIdEmpresa().equals(idEmpresa))
                return ResponseEntity.status(403).body("No puedes modificar propuestas de otra empresa");

            if (data.getTitulo() != null) p.setTitulo(data.getTitulo());
            if (data.getDescripcion() != null) p.setDescripcion(data.getDescripcion());
            if (data.getRequisitos() != null) p.setRequisitos(data.getRequisitos());
            if (data.getSalario() != null) p.setSalario(data.getSalario());

            if (data.getEstado() != null) {
                EstadoPropuesta est = estadoRepo.findById(data.getEstado().getIdEstado()).orElse(null);
                p.setEstado(est);
            }

            if (data.getCategoria() != null) {
                Categoria c = categoriaRepo.findById(data.getCategoria().getIdCategoria()).orElse(null);
                p.setCategoria(c);
            }

            return ResponseEntity.ok(propuestaRepo.save(p));

        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(
            @RequestHeader("empresa-id") Integer idEmpresa,
            @PathVariable Integer id
    ) {
        return propuestaRepo.findById(id).map(p -> {

            if (!p.getEmpresa().getIdEmpresa().equals(idEmpresa))
                return ResponseEntity.status(403).body("No puedes eliminar propuestas de otra empresa");

            propuestaRepo.delete(p);
            return ResponseEntity.ok("Propuesta eliminada");

        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Propuesta> listarMisPropuestas(
            @RequestHeader("empresa-id") Integer idEmpresa
    ) {
        return propuestaRepo.findByEmpresa_IdEmpresa(idEmpresa);
    }
}
