package com.hpaez.api.inventario.business.controller.publics;

import static java.util.Objects.isNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hpaez.api.inventario.business.entity.CategoriaEntity;
import com.hpaez.api.inventario.business.services.CategoriaService;
import com.hpaez.api.inventario.business.services.ServiceException;
import static com.hpaez.api.inventario.business.controller.constants.ControllerConstant.MSG_INTERNAL_ERROR;
import static com.hpaez.api.inventario.business.controller.constants.ControllerConstant.MSG_BAD_REQUEST;

@RestController
@RequestMapping("/public/api/v1/categorias")
public class CategoriaController {
	private Map<String, String> map = new HashMap<>();
	private final CategoriaService categoriaService;

	public CategoriaController(CategoriaService categoriaService) {
		this.categoriaService = categoriaService;
	}

	@GetMapping("/all")
	public ResponseEntity<?> getAll() {

		try {
			List<CategoriaEntity> lstCategoriaEntity = this.categoriaService.findAll();
			if (lstCategoriaEntity.isEmpty()) {
				return ResponseEntity.noContent().build();
			} else {
				return ResponseEntity.ok(lstCategoriaEntity);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") int id) {
		try {
			Optional<CategoriaEntity> optCategoriaEntity = this.categoriaService.findById(id);
			if (optCategoriaEntity.isEmpty()) {
				return ResponseEntity.noContent().build();
			} else {
				return ResponseEntity.ok(optCategoriaEntity);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}
	
	@PostMapping
	public ResponseEntity<?> save(@RequestBody CategoriaEntity categoriaEntity){

		try {
			CategoriaEntity oCategoriaEntity = this.categoriaService.save(categoriaEntity);
			if (isNull(oCategoriaEntity)) {
				map.put("alerta", MSG_BAD_REQUEST);
				return ResponseEntity.badRequest().body(map);
			} else {
				return new ResponseEntity<>(oCategoriaEntity,HttpStatus.CREATED);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable("id") int id, @RequestBody CategoriaEntity categoriaEntity){
		try {
			CategoriaEntity oCategoriaEntity = this.categoriaService.update(id,categoriaEntity);
			if (isNull(oCategoriaEntity)) {
				map.put("alerta", MSG_BAD_REQUEST);
				return ResponseEntity.badRequest().body(map);
			} else {
				return ResponseEntity.ok(oCategoriaEntity);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") int id){

		try {
			this.categoriaService.delete(id);
			return ResponseEntity.ok().build();
		} catch (ServiceException e) {
			map.put("error", e.getMessage());
			return ResponseEntity.badRequest().body(map);
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}
}
