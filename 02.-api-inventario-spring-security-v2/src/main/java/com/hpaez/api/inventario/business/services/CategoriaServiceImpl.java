package com.hpaez.api.inventario.business.services;

import java.util.List;
import java.util.Optional;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.hpaez.api.inventario.business.entity.CategoriaEntity;
import com.hpaez.api.inventario.business.repository.CategoriaRepository;

@Service
public class CategoriaServiceImpl implements CategoriaService {

	private final CategoriaRepository categoriaRepository;
	
	public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
		this.categoriaRepository = categoriaRepository;
	}

	@Override
	public Optional<CategoriaEntity> findById(Integer id) throws ServiceException {
		try {
			return this.categoriaRepository.findById(id);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@Override
	public List<CategoriaEntity> findAll() throws ServiceException {
		try {
			return this.categoriaRepository.findByDescripcion("%");
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@PreAuthorize("hasAnyRole('ADMIN','SUPER')")
	@Override
	public CategoriaEntity save(CategoriaEntity categoriaEntity) throws ServiceException {
		try {
			categoriaEntity.setEstado("1");
			return this.categoriaRepository.save(categoriaEntity);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@PreAuthorize("hasAnyRole('ADMIN','SUPER')")
	@Override
	public CategoriaEntity update(Integer id, CategoriaEntity categoriaEntity) throws ServiceException {
		try {
			Optional<CategoriaEntity> optCategoriaEntity = categoriaRepository.findById(id);

			if (optCategoriaEntity.isPresent()) {
				CategoriaEntity oCategoriaEntity = optCategoriaEntity.get();
				oCategoriaEntity.setId(id);
				oCategoriaEntity.setDescripcion(categoriaEntity.getDescripcion());
				oCategoriaEntity.setNombreCategoria(categoriaEntity.getNombreCategoria());

				return this.categoriaRepository.save(oCategoriaEntity);
			}

			return this.categoriaRepository.save(categoriaEntity);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
	}

	@PreAuthorize("hasRole('ADMIN')")
	@Transactional
	@Override
	public void delete(Integer id) throws ServiceException {
		try {
			Optional<CategoriaEntity> optCategoriaEntity = categoriaRepository.findById(id);

			if (optCategoriaEntity.isEmpty()) {
				throw new ServiceException(String.format("No existe categoria con el id %s", id));
			}
			categoriaRepository.updateEstado(id);
		} catch (Exception e) {
			throw new ServiceException(e);
		}	
	}
}
