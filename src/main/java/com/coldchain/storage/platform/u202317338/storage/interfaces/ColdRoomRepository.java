package com.coldchain.storage.platform.u202317338.storage.interfaces;

import com.coldchain.storage.platform.u202317338.storage.domain.model.aggregates.ColdRoom;


import  java.util.List;
import java.util.Optional;

public interface ColdRoomRepository
{
    List<ColdRoom> findAll();
    Optional<ColdRoom> findById(Long id);
    boolean isEmpty();
    ColdRoom save(ColdRoom coldRoom);

}
