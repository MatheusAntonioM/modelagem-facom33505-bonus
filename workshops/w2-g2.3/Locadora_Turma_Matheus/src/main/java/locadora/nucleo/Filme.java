package locadora.nucleo;

public record Filme(int id, String titulo, boolean estaAlugado) {
    public Filme alugar() {
        return new Filme(id, titulo, true);
    }
}
