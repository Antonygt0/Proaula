package Chambing.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.Departamento;
public interface  DepartamentoRepository extends JpaRepository<Departamento, Integer> {
    
}
