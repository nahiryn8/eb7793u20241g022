package com.coldchain.storage.platform.u20241g022.Rooms.application.acl;

import com.coldchain.storage.platform.u20241g022.Rooms.application.queries.GetColdRoomByIdQuery;
import com.coldchain.storage.platform.u20241g022.Rooms.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u20241g022.Rooms.interfaces.acl.ConservationContextFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Application-layer implementation of the conservation ACL facade.
 *
 * <p>Translates the conservation domain into primitives so other bounded contexts can validate
 * room viability without leaking conservation internal models.</p>
 *
 * @author u20241g022
 */
@Service
public class ConservationContextFacadeImpl implements ConservationContextFacade {

    private final ColdRoomQueryService ColdRoomQueryService;

    public ConservationContextFacadeImpl(ColdRoomQueryService ColdRoomQueryService) {
        this.ColdRoomQueryService = ColdRoomQueryService;
    }

    @Override
    public Optional<String> fetchConservationStatus(Long ColdRoomId) {
        if (ColdRoomId == null) {
            return Optional.empty();
        }
        return ColdRoomQueryService.handle(new GetColdRoomByIdQuery(ColdRoomId))
                .map(ColdRoom -> ColdRoom.conservationStatus().name());
    }
}
