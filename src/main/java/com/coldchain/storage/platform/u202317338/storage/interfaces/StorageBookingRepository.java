package com.coldchain.storage.platform.u202317338.storage.interfaces;

import com.coldchain.storage.platform.u202317338.storage.domain.model.aggregates.StorageBooking;


public interface StorageBookingRepository {
        StorageBooking save(StorageBooking storageBooking);

}
