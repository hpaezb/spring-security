package com.hpaez.api.inventario.business.controller.privates.gestion;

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
import com.hpaez.api.inventario.business.entity.ProductoEntity;
import com.hpaez.api.inventario.business.services.ProductoService;
import com.hpaez.api.inventario.business.services.ServiceException;
import static com.hpaez.api.inventario.business.controller.constants.ControllerConstant.MSG_INTERNAL_ERROR;
import static com.hpaez.api.inventario.business.controller.constants.ControllerConstant.MSG_BAD_REQUEST;

@RestController
@RequestMapping("/private/api/v1/productos/gestion/super")
public class ProductoGestionSuperController {

	private Map<String, String> map = new HashMap<>();	
	private final ProductoService productoService;

	public ProductoGestionSuperController(ProductoService productoService) {
		this.productoService = productoService;
	}
	
	@GetMapping("/all")
	public ResponseEntity<?> getAll() {

		try {
			List<ProductoEntity> lstProductoEntity = this.productoService.findAll();
			if (lstProductoEntity.isEmpty()) {
				return ResponseEntity.noContent().build();
			} else {
				return ResponseEntity.ok(lstProductoEntity);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") int id) {
		try {
			Optional<ProductoEntity> optProductoEntity = this.productoService.findById(id);
			if (optProductoEntity.isEmpty()) {
				return ResponseEntity.noContent().build();
			} else {
				return ResponseEntity.ok(optProductoEntity);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}
	
	@PostMapping
	public ResponseEntity<?> save(@RequestBody ProductoEntity productoEntity){

		try {
			ProductoEntity oProductoEntity = this.productoService.save(productoEntity);
			if (isNull(oProductoEntity)) {
				map.put("alerta", MSG_BAD_REQUEST);
				return ResponseEntity.badRequest().body(map);
			} else {
				return new ResponseEntity<>(oProductoEntity,HttpStatus.CREATED);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable("id") int id, @RequestBody ProductoEntity productoEntity){
		try {
			ProductoEntity oProductoEntity = this.productoService.update(id,productoEntity);
			if (isNull(oProductoEntity)) {
				map.put("alerta", MSG_BAD_REQUEST);
				return ResponseEntity.badRequest().body(map);
			} else {
				return ResponseEntity.ok(oProductoEntity);
			}
		} catch (Exception e) {
			map.put("error", MSG_INTERNAL_ERROR);
			return ResponseEntity.internalServerError().body(map);
		}
	}	

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") int id){

		try {
			this.productoService.delete(id);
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
