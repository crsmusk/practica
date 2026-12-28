package com.example.hotel.handlerExceptions;

public class Error {
    private int estado;
    private long time;
    private String mensaje;

    public Error(int estado, long time, String mensaje) {
        this.estado = estado;
        this.time = time;
        this.mensaje = mensaje;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
