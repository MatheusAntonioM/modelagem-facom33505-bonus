package locadora.nucleo;

public class FilmeJaAlugadoException extends RuntimeException {
    public FilmeJaAlugadoException() {
        super("Exemplar já alugado");
    }
}
