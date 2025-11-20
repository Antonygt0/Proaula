package Chambing.demo.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import Chambing.demo.Model.Propuesta;

public interface PropuestaRepository extends JpaRepository<Propuesta, Integer> {
        List<Propuesta> findByEmpresa_IdEmpresa(Integer idEmpresa);
    List<Propuesta> findByEstado_IdEstado(Integer idEstado);
    List<Propuesta> findByCategoria_IdCategoria(Integer idCategoria);
    Optional<Propuesta> findByIdPropuestaAndEmpresa_IdEmpresa(Integer idPropuesta, Integer idEmpresa);
    @Query("""
    SELECT p FROM Propuesta p
    JOIN FETCH p.empresa
    JOIN FETCH p.categoria
    JOIN FETCH p.estado
""")
List<Propuesta> findAllConDetalles();
}