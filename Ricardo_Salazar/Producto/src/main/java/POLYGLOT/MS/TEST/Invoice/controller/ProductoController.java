package POLYGLOT.MS.TEST.Invoice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import POLYGLOT.MS.TEST.Invoice.model.ProductoModel;
import POLYGLOT.MS.TEST.Invoice.routes.Routes;
import POLYGLOT.MS.TEST.Invoice.service.IProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping(Routes . BASE)
@Tag(name = "Productos", description = "Operaciones de actualizar precios")

public class ProductoController {

@Autowired
private IProductoService accountService;

@GetMapping()
public List<ProductoModel> get() {
    return accountService.findAll();
    }
    @Operation(summary = "Actualizar precio producto")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Precio del producto actualizado correctamente", content = @Content(schema = @Schema(implementation = ProductoModel.class))),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })


    @PutMapping(Routes . ACTUALIZAR_POR_ID)
    public ResponseEntity<ProductoModel> updateProducto(
        @PathVariable Integer id,
        @RequestBody ProductoModel productoDetails) {

        // Obtener producto existente
        ProductoModel productoExistente = accountService.findById(id);
        if (productoExistente == null) {
        return ResponseEntity.notFound().build();
        }

        // Actualizar campos
        productoExistente.setNombre(productoDetails.getNombre());
        productoExistente.setPrecio(productoDetails.getPrecio());

        // Guardar cambios
        ProductoModel productoActualizado = accountService.update(productoExistente);

        return ResponseEntity.ok(productoActualizado);
        }
        }
