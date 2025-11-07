package com.logistics.componentea.controller;

import com.logistics.common.integration.ComponenteIntegration;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para demostrar la integracion circular.
 * Este controlador del Componente A usa el Componente C
 * para invocar endpoints del Componente B.
 */
@RestController
@RequestMapping("/api/integracion")
@Tag(name = "Integracion", description = "Endpoints de integracion circular - Componente A invoca Componente B a traves de Componente C")
public class IntegracionController {

    @Value("${componente-b.url:http://localhost:8082}")
    private String componenteBUrl;

    @Operation(
            summary = "Obtener proveedor desde Componente B",
            description = "Demuestra la integracion circular: Componente A usa el Componente C para invocar un endpoint del Componente B y obtener informacion de un proveedor especifico."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Proveedor obtenido exitosamente desde el Componente B",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\"id\":1,\"codigo\":\"PRO-20251107000000-A3F2\",\"nombre\":\"Distribuidora El Salvador S.A.\",\"email\":\"contacto@distribuidora.com\",\"activo\":true}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "404", description = "Proveedor no encontrado en el Componente B"),
            @ApiResponse(responseCode = "500", description = "Error al conectar con el Componente B")
    })
    @GetMapping(value = "/proveedor/{proveedorId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> obtenerProveedorDesdeComponenteB(
            @Parameter(description = "ID del proveedor a obtener del Componente B", example = "1")
            @PathVariable Long proveedorId) {

        try {
            String proveedorJson = ComponenteIntegration.obtenerProveedorDesdeComponenteB(proveedorId, componenteBUrl);
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(proveedorJson);
        } catch (RuntimeException e) {
            return ResponseEntity.status(500)
                    .body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    @Operation(
            summary = "Listar todos los proveedores desde Componente B",
            description = "Demuestra la integracion circular: Componente A usa el Componente C para invocar un endpoint del Componente B y listar todos los proveedores."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista de proveedores obtenida exitosamente desde el Componente B",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "[{\"id\":1,\"codigo\":\"PRO-20251107000000-A3F2\",\"nombre\":\"Distribuidora El Salvador S.A.\",\"email\":\"contacto@distribuidora.com\",\"activo\":true}]"
                            )
                    )
            ),
            @ApiResponse(responseCode = "500", description = "Error al conectar con el Componente B")
    })
    @GetMapping(value = "/proveedores", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> listarProveedoresDesdeComponenteB() {
        try {
            String proveedoresJson = ComponenteIntegration.listarProveedoresDesdeComponenteB(componenteBUrl);
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(proveedoresJson);
        } catch (RuntimeException e) {
            return ResponseEntity.status(500)
                    .body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}