package Chambing.demo.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.Postulacion;
public interface PostulacionRepository extends JpaRepository<Postulacion, Integer> {
    boolean existsByUsuarioIdUsuarioAndPropuestaIdPropuesta(Integer idUsuario, Integer idPropuesta);
    List<Postulacion> findByPropuesta_IdPropuesta(Integer idPropuesta);
    boolean existsByUsuario_IdUsuarioAndPropuesta_IdPropuesta(Integer idUsuario, Integer idPropuesta);
    List<Postulacion> findByUsuario_IdUsuario(Integer idUsuario);
}