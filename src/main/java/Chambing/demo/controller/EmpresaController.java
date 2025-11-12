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

import Chambing.demo.Model.Empresa;
import Chambing.demo.repository.DireccionRepository;
import Chambing.demo.repository.EmpresaRepository;

@RestController
@RequestMapping("/empresas")
public class EmpresaController {

    private final EmpresaRepository empresaRepo;
    private final DireccionRepository direccionRepo;

    public EmpresaController(EmpresaRepository empresaRepo, DireccionRepository direccionRepo) {
        this.empresaRepo = empresaRepo;
        this.direccionRepo = direccionRepo;
    }

    @GetMapping
    public List<Empresa> getAll() {
        return empresaRepo.findAll();
    }

    @PostMapping
    public Empresa create(@RequestBody Empresa e) {

        if (e.getDireccion() != null && e.getDireccion().getIdDireccion() != null) {
            e.setDireccion(direccionRepo.findById(e.getDireccion().getIdDireccion()).orElse(null));
        }

        return empresaRepo.save(e);
    }

    @PutMapping("/{id}")
    public Empresa update(@PathVariable Integer id, @RequestBody Empresa data) {
        Empresa e = empresaRepo.findById(id).orElse(null);
        if (e == null) return null;

        e.setNit(data.getNit());
        e.setNombreEmpresa(data.getNombreEmpresa());
        e.setCorreo(data.getCorreo());
        e.setContrasena(data.getContrasena());

        if (data.getDireccion() != null && data.getDireccion().getIdDireccion() != null) {
            e.setDireccion(direccionRepo.findById(data.getDireccion().getIdDireccion()).orElse(null));
        }

        return empresaRepo.save(e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        empresaRepo.deleteById(id);
    }
}
