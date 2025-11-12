package Chambing.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.Propuesta;

public interface PropuestaRepository extends JpaRepository<Propuesta, Integer> {}