package com.utn.productos_api.exception;

import java.time.LocalDateTime;

public class ErrorResponse {

    private LocalDateTime timestamp;
    private Integer statusCode;
    private String mensaje;
    private String ruta;

    // Constructores
    public ErrorResponse() {
    }

    public ErrorResponse(LocalDateTime timestamp, Integer statusCode, String mensaje, String ruta) {
        this.timestamp = timestamp;
        this.statusCode = statusCode;
        this.mensaje = mensaje;
        this.ruta = ruta;
    }

    // Getters y Setters
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }
}
