package com.pathfinderApplication.PathFinderApplication.exception;

public record ErrorResponse(
	String error,
	String message,
	int status
) {}
