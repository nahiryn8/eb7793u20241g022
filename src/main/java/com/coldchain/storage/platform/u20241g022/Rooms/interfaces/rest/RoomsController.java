package com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest;

import com.coldchain.storage.platform.u20241g022.Rooms.application.commandservices.ColdRoomCommandService;
import com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.resources.ColdRoomResource;
import com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.resources.UpdateColdRoomResource;
import com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.transform.ColdRoomResourceFromEntityAssembler;
import com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.transform.UpdateColdRoomCommandFromResourceAssembler;
import com.coldchain.storage.platform.u20241g022.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST controller that exposes the booking profile update operation of rooms sanctuaries.
 *
 * @author u20241g022
 */
@RestController
@RequestMapping(value = "/api/v1/cold-rooms", produces = APPLICATION_JSON_VALUE)
@Tag(name = "room Profiles", description = "rooms room booking profile endpoints")
public class RoomsController {

    private final ColdRoomCommandService ColdRoomCommandService;

    /**
     * Constructor.
     *
     * @param ColdRoomCommandService the {@link ColdRoomCommandService} instance
     */
    public RoomsController(ColdRoomCommandService ColdRoomCommandService) {
        this.ColdRoomCommandService = ColdRoomCommandService;
    }

    /**
     * Updates the booking parameters of a room profile.
     *
     * @param ColdRoomId the room profile identifier
     * @param resource           the booking parameters to update
     * @return the updated {@link ColdRoomResource} or a localized problem detail
     */
    @PutMapping(value = "/{ColdRoomId}", consumes = APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Update the booking parameters of a room profile",
            description = "Updates protectedactiveBookingId, BoookingRichnessIndex and roomDegradationRate. ")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "room profile updated successfully",
                    content = @Content(schema = @Schema(implementation = ColdRoomResource.class))
            ),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "room profile not found"),
            @ApiResponse(responseCode = "422", description = "Business rule violation")
    })
    public ResponseEntity<?> updateColdRoom(
            @PathVariable
            @Parameter(description = "Unique room profile identifier", example = "1", required = true)
            Long ColdRoomId,
            @RequestBody @Valid UpdateColdRoomResource resource
    ) {
        var updateColdRoomCommand =
                UpdateColdRoomCommandFromResourceAssembler.toCommandFromResource(ColdRoomId, resource);
        var result = ColdRoomCommandService.handle(updateColdRoomCommand);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ColdRoomResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.OK
        );
    }
}
