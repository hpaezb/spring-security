package com.hpaez.api.inventario.business.controller.privates.consulta;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hpaez.api.inventario.business.entity.ProductoEntity;
import com.hpaez.api.inventario.business.services.ProductoService;
import static com.hpaez.api.inventario.business.controller.constants.ControllerConstant.MSG_INTERNAL_ERROR;

@RestController
@RequestMapping("/private/api/v1/productos/consulta")
public class ProductoConsultaController {

	private Map<String, String> map = new HashMap<>();	
	private final ProductoService productoService;

	public ProductoConsultaController(ProductoService productoService) {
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
}
