package Chambing.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Chambing.demo.Model.TipoDocumento;

public interface TipoDocumentoRepository extends JpaRepository<TipoDocumento, Integer> {
}