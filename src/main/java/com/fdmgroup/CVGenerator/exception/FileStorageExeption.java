package com.fdmgroup.CVGenerator.exception;


public class FileStorageExeption extends RuntimeException {
    private static final long serialVersionUID = 1L;

	public FileStorageExeption(String message) {
        super(message);
    }

    public FileStorageExeption(String message, Throwable cause) {
        super(message, cause);
    }
}