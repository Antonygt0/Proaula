package Chambing.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}