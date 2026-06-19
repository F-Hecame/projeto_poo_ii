package br.edu.suainstituicao.biblioteca.services.exceptions;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(Object id) {
        super("Recurso não encontrado. ID " + id);
    }
}