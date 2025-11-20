package Chambing.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Usuario findByEmail(String email);
    Usuario findByEmailAndContrasena(String email, String contrasena);
    boolean existsByEmail(String email);
}