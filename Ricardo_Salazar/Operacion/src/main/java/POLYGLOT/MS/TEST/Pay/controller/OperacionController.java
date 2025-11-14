package POLYGLOT.MS.TEST.Pay.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import POLYGLOT.MS.TEST.Pay.dto.PayRequest;
// import POLYGLOT.MS.TEST.Pay.message.PayMessagePublish;
import POLYGLOT.MS.TEST.Pay.model.OperacionModel;
import POLYGLOT.MS.TEST.Pay.routes.Routes;
import POLYGLOT.MS.TEST.Pay.service.IOperacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping(Routes.BASE)
@Tag(name = "Operaciones", description = "Endpoint para gestionar operaciones")


public class OperacionController {

    @Autowired
    IOperacionService payService;

    Logger logger = LoggerFactory.getLogger(OperacionController.class);

        
    @Operation(summary = "Registrar operación", description = "Guarda una nueva operación en el sistema.")
        @ApiResponses({
                        @ApiResponse(responseCode = "201", description = "Operación registrada correctamente", content = @Content(schema = @Schema(implementation = OperacionModel.class))),
                        @ApiResponse(responseCode = "500", description = "Error en el servidor")
        })


    
    @PostMapping(Routes.REGISTRAR) // direccionamos a la ruta yha centralizada
    public ResponseEntity<OperacionModel> registrar(@RequestBody OperacionModel request) {
        try {
            OperacionModel saved = payService.add(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            logger.error("Error registrando operación: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
