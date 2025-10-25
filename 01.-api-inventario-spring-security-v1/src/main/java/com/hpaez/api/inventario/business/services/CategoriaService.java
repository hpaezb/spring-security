package com.hpaez.api.inventario.business.services;

import java.util.List;
import java.util.Optional;
import com.hpaez.api.inventario.business.entity.CategoriaEntity;

public interface CategoriaService {
	Optional<CategoriaEntity> findById(Integer id) throws ServiceException;
	List<CategoriaEntity> findAll() throws ServiceException;
	CategoriaEntity save( CategoriaEntity categoriaEntity) throws ServiceException;
	CategoriaEntity update(Integer id, CategoriaEntity categoriaEntity) throws ServiceException;
	void delete(Integer id) throws ServiceException;
}
