package Chambing.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.EstadoPostulacion;

public interface EstadoPostulacionRepository extends JpaRepository<EstadoPostulacion, Integer> {
    EstadoPostulacion findByEstado(String estado);
}