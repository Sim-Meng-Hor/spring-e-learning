package com.menghor.springelearning.exception;

public record FiledErrorResponse(
        String filed,
        String reason
) {
}
