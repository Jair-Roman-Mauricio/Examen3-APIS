package com.demo.sunat.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum EstadoContribuyente {
    ACTIVO,
    BAJA,
    SUSPENDIDO,
    DESCONOCIDO;

    @JsonCreator
    public static EstadoContribuyente fromValue(String value) {
        if (value == null)
            return DESCONOCIDO;
        for (EstadoContribuyente e : values()) {
            if (e.name().equalsIgnoreCase(value)) {
                return e;
            }
        }
        return DESCONOCIDO;
    }
}
