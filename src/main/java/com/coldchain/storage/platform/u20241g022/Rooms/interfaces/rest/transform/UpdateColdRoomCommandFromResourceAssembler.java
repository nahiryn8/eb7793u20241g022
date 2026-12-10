package com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.transform;

import com.coldchain.storage.platform.u20241g022.Rooms.application.commands.UpdateColdRoomCommand;
import com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.resources.UpdateColdRoomResource;

/**
 * Assembler that transforms an {@link UpdateColdRoomResource} into an
 * {@link UpdateColdRoomCommand}.
 *
 * @author u20241g022
 */
public final class UpdateColdRoomCommandFromResourceAssembler {

    private UpdateColdRoomCommandFromResourceAssembler() {
    }

    /**
     * Transforms the request resource into a command.
     *
     * @param ColdRoomId the room profile identifier from the path variable
     * @param resource           the request resource
     * @return the assembled command
     */
    public static UpdateColdRoomCommand toCommandFromResource(
            Long ColdRoomId,
            UpdateColdRoomResource resource) {
        return new UpdateColdRoomCommand(
                ColdRoomId,
                resource.protectedactiveBookingId(),
                resource.speciesRichnessIndex(),
                resource.roomDegradationRate());
    }
}
