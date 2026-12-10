package com.coldchain.storage.platform.u202317338.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202317338.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202317338.shared.domain.model.ValueObjects.StorageCapacity;
import com.coldchain.storage.platform.u202317338.storage.domain.model.valueobjects.Room;
import com.coldchain.storage.platform.u202317338.storage.domain.model.valueobjects.RoomStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;


public class ColdRoom extends  AbstractDomainAggregateRoot<ColdRoom>{

    @Getter
    private  Long id;

    @Getter
    private Room room;

    @Getter
    private String locationCode;

    @Getter
    private StorageCapacity availableCapacity;

    @Getter
    private long activeBookingId;

    public ColdRoom(Long id, Room room, String locationCode, StorageCapacity availableCapacity, Long activeBookingId)
    {
        this.id = id;
        this.room = Objects.requireNonNull(room, "roomCode must not be");
                if (locationCode == null || locationCode.isBlank()){
                    throw new IllegalArgumentException("locationCode must be null");

                }
                this.locationCode = locationCode;
                this.availableCapacity = Objects.requireNonNull(availableCapacity, "availableCapacity must be null");
                this.activeBookingId= activeBookingId;
    }

    public static ColdRoom create(Room room, String locationCode, StorageCapacity availableCapacity){
        return  new ColdRoom(null, room, locationCode, availableCapacity, null);

    }
    public static ColdRoom constitute(Long id, Room room, String  locationCode, StorageCapacity availableCapacity,Long activeBookingId)
    {
        return  new ColdRoom(id, room, locationCode, availableCapacity, activeBookingId);

    }

    public RoomStatus getRoomStatus(){
        boolean hasCapacity = availableCapacity.amount().compareTo(BigDecimal.ZERO) > 0;
        boolean  hasFreeReceptionPoint = availableCapacity == null;
        return (hasCapacity && hasFreeReceptionPoint ) ? RoomStatus.AVAILABLE : RoomStatus.UNAVAILABLE;
    }

    public boolean isEligibleForBooking()
    {
        return getRoomStatus() == RoomStatus.AVAILABLE;

    }

    public void reserveCapacity(Long bookingId, StorageCapacity requestedCapacity){
        Objects.requireNonNull(bookingId, "booking must  be null");
        Objects.requireNonNull(requestedCapacity, " requested must be null");
        if (!isEligibleForBooking()){
            throw new IllegalArgumentException("Cold Room is not available for Booking");

        }

        this.availableCapacity = this.availableCapacity.subtract(requestedCapacity);
        this.activeBookingId = bookingId;
    }

}
