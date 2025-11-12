package Chambing.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.Direccion;

public interface DireccionRepository extends JpaRepository<Direccion, Integer> {}