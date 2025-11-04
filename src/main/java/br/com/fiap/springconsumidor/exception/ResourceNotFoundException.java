package br.com.fiap.springconsumidor.exception;

// Esta é a exceção customizada que o Controller está tentando importar.
// Ela é disparada quando um item (como uma Reclamacao) não é encontrado pelo ID.
// O GlobalExceptionHandler interceptará esta exceção e retornará o status HTTP 404.
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Construtor para a exceção com uma mensagem de erro detalhada.
     * @param message A mensagem de erro.
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
