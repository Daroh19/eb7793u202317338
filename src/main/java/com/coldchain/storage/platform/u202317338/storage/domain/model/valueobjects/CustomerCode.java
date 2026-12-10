package com.coldchain.storage.platform.u202317338.storage.domain.model.valueobjects;

public record CustomerCode(String value) {

    public CustomerCode {
        if (value== null || !value.matches("^[A-Z]{3}\\d{3}$")){
            throw new IllegalArgumentException("Cuustomer Code must consist of 3  uppercase");
        }

    }
}
