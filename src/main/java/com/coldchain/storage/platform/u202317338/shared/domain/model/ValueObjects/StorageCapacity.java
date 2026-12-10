package com.coldchain.storage.platform.u202317338.shared.domain.model.ValueObjects;


import java.math.BigDecimal;
import java.util.Objects;
import java.util.Set;



public record StorageCapacity(BigDecimal amount, String unit) {

    private static final Set<String> VALID_UNITS = Set.of("KG" , "TON");
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("999899.99");

    public StorageCapacity {

        if (amount == null){

            throw new IllegalArgumentException( "Capacity amount must not  be null");
        }
        if (amount.compareTo(BigDecimal.ZERO)< 0){
        throw new IllegalArgumentException("Capacity amount must not  be null");

        }
        if (amount.stripTrailingZeros().scale() > 2){
            throw  new IllegalArgumentException("Capacity amount exceeds Decimal, limit ");

        }
        if (amount.compareTo(MAX_AMOUNT) > 0){
            throw  new IllegalArgumentException("Capacity amount exceeds Decimal, limit ");

        }
        if (unit == null || !VALID_UNITS.contains(unit)){
            throw  new IllegalArgumentException("Capacity unit must be KG");

        }

    }

    public StorageCapacity subtract(StorageCapacity other){
        Objects.requireNonNull(other, "Capacity to subtract must not be null");
        if (!this.unit.equals(other.unit))
        {
            throw  new IllegalArgumentException("Capacity to subtract must not be null");

        }
        BigDecimal result = this.amount.subtract(other.amount);
        if (result.compareTo(BigDecimal.ZERO) < 0){
            throw  new IllegalArgumentException("Capacity to subtract must not be null");
        }
        return new StorageCapacity(result, this.unit);

    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;
        if (!(o instanceof StorageCapacity that) )return false;
        return this.amount.compareTo(that.amount) == 0 && Objects.equals(this.unit, that.unit);
    }

    public int Hash(){
        return Objects.hash(amount.stripTrailingZeros(),unit);


    }
}
