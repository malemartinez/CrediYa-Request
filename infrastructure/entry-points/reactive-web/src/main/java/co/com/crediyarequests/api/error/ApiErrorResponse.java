package co.com.crediyarequests.api.error;

public record ApiErrorResponse(
        int status,
        String error,
        Object message,
        String path
) {}
