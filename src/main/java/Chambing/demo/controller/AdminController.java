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

import Chambing.demo.Model.Categoria;
import Chambing.demo.Model.EstadoPostulacion;
import Chambing.demo.Model.Postulacion;
import Chambing.demo.repository.CategoriaRepository;
import Chambing.demo.repository.EmpresaRepository;
import Chambing.demo.repository.EstadoPostulacionRepository;
import Chambing.demo.repository.PostulacionRepository;
import Chambing.demo.repository.PropuestaRepository;
import Chambing.demo.repository.UsuarioRepository;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired private UsuarioRepository usuarioRepo;
    @Autowired private EmpresaRepository empresaRepo;
    @Autowired private PropuestaRepository propuestaRepo;
    @Autowired private CategoriaRepository categoriaRepo;
    @Autowired private EstadoPostulacionRepository estadoPostRepo;
    @Autowired private PostulacionRepository postulacionRepo;

    @GetMapping("/usuarios")
    public ResponseEntity<?> listarUsuarios() {
        return ResponseEntity.ok(usuarioRepo.findAll());
    }

    @DeleteMapping("/usuario/{id}")
    public ResponseEntity<?> eliminarUsuario(@PathVariable Integer id) {
        if (!usuarioRepo.existsById(id))
            return ResponseEntity.badRequest().body("Usuario no encontrado");

        usuarioRepo.deleteById(id);
        return ResponseEntity.ok("Usuario eliminado");
    }

    @GetMapping("/empresas")
    public ResponseEntity<?> listarEmpresas() {
        return ResponseEntity.ok(empresaRepo.findAll());
    }

    @DeleteMapping("/empresa/{id}")
    public ResponseEntity<?> eliminarEmpresa(@PathVariable Integer id) {
        if (!empresaRepo.existsById(id))
            return ResponseEntity.badRequest().body("Empresa no encontrada");

        empresaRepo.deleteById(id);
        return ResponseEntity.ok("Empresa eliminada");
    }

    @GetMapping("/propuestas")
    public ResponseEntity<?> listarPropuestas() {
        return ResponseEntity.ok(propuestaRepo.findAllConDetalles());
    }

    @DeleteMapping("/propuesta/{id}")
    public ResponseEntity<?> eliminarPropuesta(@PathVariable Integer id) {
        if (!propuestaRepo.existsById(id))
            return ResponseEntity.badRequest().body("Propuesta no encontrada");

        propuestaRepo.deleteById(id);
        return ResponseEntity.ok("Propuesta eliminada");
    }
    @GetMapping("/categorias")
    public ResponseEntity<?> listarCategorias() {
        return ResponseEntity.ok(categoriaRepo.findAll());
    }

    @PostMapping("/categoria")
    public ResponseEntity<?> crearCategoria(@RequestBody Categoria c) {
        return ResponseEntity.ok(categoriaRepo.save(c));
    }


    @DeleteMapping("/categoria/{id}")
    public ResponseEntity<?> eliminarCategoria(@PathVariable Integer id) {
        if (!categoriaRepo.existsById(id))
            return ResponseEntity.badRequest().body("Categoría no encontrada");

        categoriaRepo.deleteById(id);
        return ResponseEntity.ok("Categoría eliminada");
    }

    @GetMapping("/estadosPostulacion")
    public ResponseEntity<?> listarEstados() {
        return ResponseEntity.ok(estadoPostRepo.findAll());
    }

    @PostMapping("/estadoPostulacion")
    public ResponseEntity<?> crearEstado(@RequestBody EstadoPostulacion e) {
        return ResponseEntity.ok(estadoPostRepo.save(e));
    }

    @GetMapping("/postulaciones")
    public ResponseEntity<?> listarTodasPostulaciones() {
        return ResponseEntity.ok(postulacionRepo.findAll());
    }

    @PutMapping("/postulacion/{id}/estado/{idEstado}")
    public ResponseEntity<?> cambiarEstado(
            @PathVariable Integer id,
            @PathVariable Integer idEstado
    ) {

        Postulacion p = postulacionRepo.findById(id).orElse(null);
        EstadoPostulacion e = estadoPostRepo.findById(idEstado).orElse(null);

        if (p == null)
            return ResponseEntity.badRequest().body("Postulación no encontrada");

        if (e == null)
            return ResponseEntity.badRequest().body("Estado no válido");

        p.setEstadoPostulacion(e);
        return ResponseEntity.ok(postulacionRepo.save(p));
    }

}
