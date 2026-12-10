package com.coldchain.storage.platform.u20241g022.Rooms.interfaces.acl;

import java.util.Optional;

/**
 * ACL facade that exposes conservation bounded context capabilities to other contexts.
 *
 * <p>Provides a simplified integration surface so external bounded contexts can verify the
 * availability of a room without coupling to conservation internal models.</p>
 *
 * @author u20241g022
 */
public interface ConservationContextFacade {

    /**
     * Fetches the calculated conservation status name of a room profile.
     *
     * @param ColdRoomId the room profile identifier
     * @return an optional holding the status name ({@code STABLE} or {@code CRITICAL_ALERT}),
     * empty when the room profile does not exist
     */
    Optional<String> fetchConservationStatus(Long ColdRoomId);
}
