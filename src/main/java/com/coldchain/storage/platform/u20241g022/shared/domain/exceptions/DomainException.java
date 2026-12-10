package com.coldchain.storage.platform.u20241g022.shared.domain.exceptions;

/**
 * Base class for all domain exceptions raised by business rules across bounded contexts.
 *
 * <p>Carries a machine-readable error code that is translated locally into a localized
 * RFC 9457 ProblemDetail response by the interfaces layer.</p>
 *
 * @author u201621873
 */
public abstract class DomainException extends RuntimeException {

    private final String errorCode;

    /**
     * Creates a domain exception.
     *
     * @param errorCode machine-readable error code used for HTTP status and i18n message resolution
     * @param message   human-readable, non-localized description of the violation
     */
    protected DomainException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    /**
     * Returns the machine-readable error code of this domain exception.
     *
     * @return the error code
     */
    public String getErrorCode() {
        return errorCode;
    }
}
