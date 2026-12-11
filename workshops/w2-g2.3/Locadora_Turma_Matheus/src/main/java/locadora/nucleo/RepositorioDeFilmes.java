package locadora.nucleo;

public interface RepositorioDeFilmes {
    Filme buscar(int id);
    void salvar(Filme filme);
}
