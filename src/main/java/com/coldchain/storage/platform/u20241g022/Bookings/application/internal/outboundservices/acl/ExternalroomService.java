package com.coldchain.storage.platform.u20241g022.Bookings.application.internal.outboundservices.acl;

import com.coldchain.storage.platform.u20241g022.Rooms.interfaces.acl.ConservationContextFacade;
import org.springframework.stereotype.Service;

/**
 * ACL service used by the {@code tracking} bounded context to interact with conservation capabilities.
 *
 * <p>Translates conservation responses into tracking domain language, keeping both bounded contexts
 * decoupled.</p>
 *
 * @author u20241g022
 */
@Service
public class ExternalroomService {

    private static final String STABLE_STATUS = "STABLE";

    private final ConservationContextFacade conservationContextFacade;

    /**
     * Creates the service with the conservation ACL facade dependency.
     *
     * @param conservationContextFacade conservation bounded-context facade
     */
    public ExternalroomService(ConservationContextFacade conservationContextFacade) {
        this.conservationContextFacade = conservationContextFacade;
    }

    /**
     * Verifies that the referenced room profile exists and operates in a stable state.
     *
     * @param ColdRoomId the room profile identifier to verify
     * @throws roomUnavailableException when the room does not exist or its calculated
     *                                      conservation status is {@code CRITICAL_ALERT}
     */
    public void requireStableColdRoom(Long ColdRoomId) {
        var conservationStatus = conservationContextFacade.fetchConservationStatus(ColdRoomId);
        if (conservationStatus.isEmpty()) {
            throw roomUnavailableException.notFound(ColdRoomId);
        }
        if (!STABLE_STATUS.equals(conservationStatus.get())) {
            throw roomUnavailableException.underCriticalAlert(ColdRoomId);
        }
    }
}
