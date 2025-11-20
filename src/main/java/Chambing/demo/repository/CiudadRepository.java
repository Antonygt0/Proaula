package Chambing.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.Ciudad;
public interface CiudadRepository extends JpaRepository<Ciudad, Integer> {
    
}
