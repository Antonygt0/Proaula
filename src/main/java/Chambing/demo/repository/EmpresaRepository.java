package Chambing.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.Empresa;

public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    boolean existsByCorreo(String correo);
    Empresa findByCorreoAndContrasena(String correo, String contrasena);
    Empresa findByNit(Integer nit);
    Empresa findByCorreo(String correo);
}