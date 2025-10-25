package com.hpaez.api.inventario.business.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.hpaez.api.inventario.business.entity.ProveedorEntity;

public interface ProveedorRepository extends JpaRepository<ProveedorEntity, Integer> {
	@Query(value = "select p from ProveedorEntity p where upper(p.nombreProveedor) like upper(:nombreProveedor) and p.estado='1'" ) // JPQL ( Java Persistence Query Language)
	List<ProveedorEntity> findByNombreProveedor(@Param("nombreProveedor") String nombreProveedor);
	
	@Modifying
	@Query(value = "update proveedor set estado='0' where id=:id", nativeQuery = true ) // SQL(Structured Query Language)
	void updateEstado(@Param("id") Integer id);
}
