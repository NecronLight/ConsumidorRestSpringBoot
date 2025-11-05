package br.com.fiap.springconsumidor.exception;

public class ResourceNotFoundException extends RuntimeException {

    /**
     * Construtor para a exceção com uma mensagem de erro detalhada.
     * @param message A mensagem de erro.
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
