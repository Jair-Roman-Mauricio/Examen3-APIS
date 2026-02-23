package com.demo.sunat.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum CondicionDomicilio {
    HABIDO,
    NO_HABIDO,
    PENDIENTE,
    DESCONOCIDO;

    @JsonCreator
    public static CondicionDomicilio fromValue(String value) {
        if (value == null)
            return DESCONOCIDO;
        for (CondicionDomicilio e : values()) {
            if (e.name().equalsIgnoreCase(value)) {
                return e;
            }
        }
        return DESCONOCIDO;
    }
}
