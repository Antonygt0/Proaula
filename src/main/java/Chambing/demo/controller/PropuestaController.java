package Chambing.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Chambing.demo.Model.Propuesta;
import Chambing.demo.repository.EmpresaRepository;
import Chambing.demo.repository.EstadoPropuestaRepository;
import Chambing.demo.repository.PropuestaRepository;

@RestController
@RequestMapping("/propuestas")
public class PropuestaController {

    private final PropuestaRepository propuestaRepo;
    private final EmpresaRepository empresaRepo;
    private final EstadoPropuestaRepository estadoRepo;

    public PropuestaController(
            PropuestaRepository propuestaRepo,
            EmpresaRepository empresaRepo,
            EstadoPropuestaRepository estadoRepo
    ) {
        this.propuestaRepo = propuestaRepo;
        this.empresaRepo = empresaRepo;
        this.estadoRepo = estadoRepo;
    }

    @GetMapping
    public List<Propuesta> getAll() {
        return propuestaRepo.findAll();
    }

    @PostMapping
    public Propuesta create(@RequestBody Propuesta p) {

        if (p.getEmpresa() != null && p.getEmpresa().getNit() != null) {
            p.setEmpresa(empresaRepo.findByNit(p.getEmpresa().getNit()));
        }

        if (p.getEstado() != null && p.getEstado().getIdEstado() != null) {
            p.setEstado(estadoRepo.findById(p.getEstado().getIdEstado()).orElse(null));
        }

        return propuestaRepo.save(p);
    }

    @PutMapping("/{id}")
    public Propuesta update(@PathVariable Integer id, @RequestBody Propuesta data) {
        Propuesta p = propuestaRepo.findById(id).orElse(null);
        if (p == null) return null;

        p.setTitulo(data.getTitulo());
        p.setDescripcion(data.getDescripcion());
        p.setRequisitos(data.getRequisitos());
        p.setSalario(data.getSalario());

        if (data.getEmpresa() != null && data.getEmpresa().getNit() != null) {
            p.setEmpresa(empresaRepo.findByNit(data.getEmpresa().getNit()));
        }

        if (data.getEstado() != null && data.getEstado().getIdEstado() != null) {
            p.setEstado(estadoRepo.findById(data.getEstado().getIdEstado()).orElse(null));
        }

        return propuestaRepo.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        propuestaRepo.deleteById(id);
    }
}
