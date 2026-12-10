package com.coldchain.storage.platform.u202317338.storage.domain.model.ValueObjects;

public record Room(String value) {

    public Room{
        if (value== null || !value.matches("^CC-\\d{6}$")){
            throw new IllegalArgumentException("Room code must follow format");
        }

    }
}
