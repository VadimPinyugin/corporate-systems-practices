package ru.aks.library.service;

import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String message) {
        super(message);
    }
}
