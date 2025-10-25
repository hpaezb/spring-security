package com.hpaez.api.inventario.business.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.hpaez.api.inventario.business.entity.CategoriaEntity;

public interface CategoriaRepository extends JpaRepository<CategoriaEntity, Integer> {
	@Query(value = "select p from CategoriaEntity p where upper(p.descripcion) like upper(:descripcion) and p.estado='1'" ) // JPQL ( Java Persistence Query Language)
	List<CategoriaEntity> findByDescripcion(@Param("descripcion") String descripcion);
	
	@Modifying
	@Query(value = "update categoria set estado='0' where id=:id", nativeQuery = true ) // SQL(Structured Query Language)
	void updateEstado(@Param("id") Integer id);
}
