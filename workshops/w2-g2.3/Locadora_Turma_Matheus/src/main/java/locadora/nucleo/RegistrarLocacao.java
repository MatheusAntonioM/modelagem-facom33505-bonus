package locadora.nucleo;

public class RegistrarLocacao implements AlugarFilme {
    private final RepositorioDeFilmes repositorio;

    public RegistrarLocacao(RepositorioDeFilmes repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public synchronized void executar(int id) {
        Filme filme = repositorio.buscar(id);
        // Atividade 1 (corrigido no workshop): confira a disponibilidade antes de registrar a locação.
        if (filme.estaAlugado()) {
            throw new FilmeJaAlugadoException();
        }
        repositorio.salvar(filme.alugar());
    }
}
