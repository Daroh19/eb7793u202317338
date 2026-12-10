package com.coldchain.storage.platform.u202317338.storage.domain.model.ValueObjects;

public record Customer(String value) {

    public Customer{
        if (value== null || !value.matches("^[A-Z]{3}\\d{3}$")){
            throw new IllegalArgumentException("Cuustomer Code must consist of 3  uppercase");
        }

    }
}
