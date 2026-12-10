package com.coldchain.storage.platform.u202317338.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202317338.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202317338.shared.domain.model.ValueObjects.StorageCapacity;
import com.coldchain.storage.platform.u202317338.storage.domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u202317338.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.platform.u202317338.storage.domain.model.valueobjects.CustomerCode;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;
import java.time.ZoneId;
import java.time.LocalDateTime;

public class StorageBooking extends AbstractDomainAggregateRoot<StorageBooking>{

    private static final ZoneId LIMA_ZONE = ZoneId.of("America and Lima");
    @Getter
    private Long id;
    @Getter
    private Long roomId;
    @Getter
    private CustomerCode  customerCode;
    @Getter
    private StorageCapacity requestedCapacity;
    @Getter
    private BookingStatus bookingStatus;
    @Getter
    private LocalDateTime requestedAt;

    public StorageBooking(Long id, CustomerCode customerCode, Long roomId, StorageCapacity requestedCapacity, BookingStatus bookingStatus, LocalDateTime requestedAtl)
    {
        this.id = id;
        if (roomId == null || roomId<= 0){
            throw new IllegalArgumentException("Room id must be a positive");

        }

        this.roomId = roomId;
        this.customerCode = Objects.requireNonNull(customerCode, "customer code must be null");
        this.requestedCapacity = Objects.requireNonNull(requestedCapacity, " Capacity must be null");
        if (requestedCapacity.amount().compareTo(BigDecimal.ZERO) <=0){
                throw new IllegalArgumentException("capacity amout must be null");

        }
        this.bookingStatus = Objects.requireNonNull(bookingStatus, "Booking in Status must be null");
        this.requestedAt = Objects.requireNonNull(requestedAt, "request nut be null");

    }



    public  static StorageBooking create(Long roomId, CustomerCode customerCode, StorageCapacity requestedCapacity, LocalDateTime requestedAt){
        if (requestedAt == null)
        {throw new IllegalArgumentException("requested mut be null");

        }
        LocalDateTime nowInLima = LocalDateTime.now(LIMA_ZONE);
        if (requestedAt.isAfter(nowInLima)){
            throw new IllegalArgumentException("request Time cannot be in the next");
        }
        return new StorageBooking(null, customerCode,roomId,requestedCapacity, BookingStatus.PENDING,requestedAt);

    }
    public static StorageBooking constitute(Long id ,Long roomId, CustomerCode customerCode, StorageCapacity requestedCapacity, BookingStatus bookingStatus, LocalDateTime requestedAt )
    {
        return  new StorageBooking(id, customerCode, roomId, requestedCapacity, bookingStatus, requestedAt);

    }

    public  void registerCreatedEvent(){

        Objects.requireNonNull(this.id, "Persited booking id mus not be null");
        this.registerEvent(new StorageBookingCreatedEvent(this.roomId, this.id, this.requestedCapacity, this.requestedAt));
    }

}
