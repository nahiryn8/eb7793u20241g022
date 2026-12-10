package com.coldchain.storage.platform.u20241g022.Bookings.interfaces.rest;

import com.coldchain.storage.platform.u20241g022.Rooms.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.coldchain.storage.platform.u20241g022.Bookings.application.commandservices.SpeciesObservationCommandService;
import com.coldchain.storage.platform.u20241g022.Bookings.interfaces.rest.resources.CreateSpeciesObservationResource;
import com.coldchain.storage.platform.u20241g022.Bookings.interfaces.rest.resources.SpeciesObservationResource;
import com.coldchain.storage.platform.u20241g022.Bookings.interfaces.rest.transform.CreateSpeciesObservationCommandFromResourceAssembler;
import com.coldchain.storage.platform.u20241g022.Bookings.interfaces.rest.transform.SpeciesObservationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST controller that exposes the species observation registration endpoint.
 *
 * @author u20241g022
 */
@RestController
@RequestMapping(value = "/api/v1/torage-bookings)", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Storage Boookings", description = "Storage booking endpoints")
public class SpeciesObservationsController {

    private final SpeciesObservationCommandService speciesObservationCommandService;

    /**
     * Constructor.
     *
     * @param speciesObservationCommandService the {@link SpeciesObservationCommandService} instance
     */
    public SpeciesObservationsController(SpeciesObservationCommandService speciesObservationCommandService) {
        this.speciesObservationCommandService = speciesObservationCommandService;
    }

    /**
     * Records a new species observation.
     *
     * @param resource the observation payload
     * @return the created {@link SpeciesObservationResource} or a localized problem detail
     */
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Record a new species observation",
            description = "Registers a species observation after verifying through the Anti-Corruption Layer "
                    + "that the room exists and its calculated conservationStatus is STABLE. "
                    + "Publishes the ObservationRecordedEvent on success.")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Species observation created successfully",
                    content = @Content(schema = @Schema(implementation = SpeciesObservationResource.class))
            ),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "room profile not found"),
            @ApiResponse(responseCode = "422", description = "room under critical alert or business rule violation")
    })
    public ResponseEntity<?> recordSpeciesObservation(@RequestBody @Valid CreateSpeciesObservationResource resource) {
        var recordSpeciesObservationCommand =
                CreateSpeciesObservationCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = speciesObservationCommandService.handle(recordSpeciesObservationCommand);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                SpeciesObservationResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );
    }
}
