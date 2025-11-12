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

import Chambing.demo.Model.Usuario;
import Chambing.demo.repository.GeneroRepository;
import Chambing.demo.repository.UsuarioRepository;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioRepository usuarioRepo;
    private final GeneroRepository generoRepo;

    public UsuarioController(UsuarioRepository usuarioRepo, GeneroRepository generoRepo) {
        this.usuarioRepo = usuarioRepo;
        this.generoRepo = generoRepo;
    }

    @GetMapping("/{id}")
    public Usuario getById(@PathVariable Integer id) {
        return usuarioRepo.findById(id).orElse(null);
    }
    @GetMapping
    public List<Usuario> getAll() {
        return usuarioRepo.findAll();
    }

    @PostMapping
    public Usuario create(@RequestBody Usuario u) {
        if (u.getGenero() != null && u.getGenero().getIdGenero() != null) {
            u.setGenero(generoRepo.findById(u.getGenero().getIdGenero()).orElse(null));
        }
        return usuarioRepo.save(u);
    }

    @PutMapping("/{id}")
    public Usuario update(@PathVariable Integer id, @RequestBody Usuario data) {
        Usuario u = usuarioRepo.findById(id).orElse(null);
        if (u == null) return null;

        u.setDocumento(data.getDocumento());
        u.setTipoDocumento(data.getTipoDocumento());
        u.setNombre(data.getNombre());
        u.setApellido(data.getApellido());
        u.setEdad(data.getEdad());
        u.setContrasena(data.getContrasena());

        if (data.getGenero() != null && data.getGenero().getIdGenero() != null) {
            u.setGenero(generoRepo.findById(data.getGenero().getIdGenero()).orElse(null));
        }

        return usuarioRepo.save(u);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        usuarioRepo.deleteById(id);
    }
}