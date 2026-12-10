package com.coldchain.storage.platform.u20241g022.shared.infrastructure.events;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Enables asynchronous execution of domain event handlers so that distributed events such as
 * {@code ObservationRecordedEvent} are consumed with low latency outside of the request thread.
 *
 * @author u20241g022
 */
@Configuration
@EnableAsync
public class AsyncEventProcessingConfiguration {
}
