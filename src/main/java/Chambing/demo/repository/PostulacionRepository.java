package Chambing.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.Postulacion;

public interface PostulacionRepository extends JpaRepository<Postulacion, Integer> {
    boolean existsByUsuarioIdUsuarioAndPropuestaIdPropuesta(Integer idUsuario, Integer idPropuesta);

}