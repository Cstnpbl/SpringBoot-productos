package com.utn.productos_api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import io.swagger.v3.oas.annotations.media.Schema;

public class ActualizarStockDTO {

    @NotNull(message = "El stock no puede ser nulo")
    @Min(value = 0, message = "El stock no puede ser negativo")
    @Schema(description = "Cantidad de stock del producto", example = "50", minimum = "0")
    private Integer stock;

    // ...existing code...
    public ActualizarStockDTO() {
    }

    public ActualizarStockDTO(Integer stock) {
        this.stock = stock;
    }

    // ...existing code...
    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
