package Chambing.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.Empresa;

public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {

    Empresa findByNit(Integer nit);
}