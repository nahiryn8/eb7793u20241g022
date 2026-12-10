package com.coldchain.storage.platform.u20241g022.Rooms.application.internal.queryservices;

import com.coldchain.storage.platform.u20241g022.Rooms.application.queries.GetAllRoomsQuery;
import com.coldchain.storage.platform.u20241g022.Rooms.application.queries.GetColdRoomByIdQuery;
import com.coldchain.storage.platform.u20241g022.Rooms.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u20241g022.Rooms.domain.repositories.ColdRoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Application service that executes conservation queries.
 *
 * @author u20241g022
 */
@Service
public class ColdRoomQueryServiceImpl implements ColdRoomQueryService {

    private final ColdRoomRepository ColdRoomRepository;

    public ColdRoomQueryServiceImpl(ColdRoomRepository ColdRoomRepository) {
        this.ColdRoomRepository = ColdRoomRepository;
    }

    @Override
    public Optional<com.coldchain.storage.platform.u20241g022.Rooms.domain.model.aggregates.ColdRoom>
    handle(GetColdRoomByIdQuery query) {
        return ColdRoomRepository.findById(query.ColdRoomId());
    }

    @Override
    public List<com.coldchain.storage.platform.u20241g022.Rooms.domain.model.aggregates.ColdRoom>
    handle(GetAllRoomsQuery query) {
        return ColdRoomRepository.findAll();
    }
}
