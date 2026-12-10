package com.coldchain.storage.platform.u20241g022.Rooms.application.commands;

/**
 * Command
 * @author u20241g022
 */
public record UpdateLastRoomCommand(
        Long ColdRoomId,
        Long observationId,
        String threatLevel) {
}
