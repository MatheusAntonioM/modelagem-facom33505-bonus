package locadora.adaptadores;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import locadora.nucleo.Filme;
import locadora.nucleo.RepositorioDeFilmes;

public class RepositorioEmMemoria implements RepositorioDeFilmes {
    private final Map<Integer, Filme> filmes = new HashMap<>();

    public Filme buscar(int id) {
        Filme filme = filmes.get(id);
        if (filme == null) {
            throw new NoSuchElementException("Exemplar não encontrado");
        }
        return filme;
    }

    public void salvar(Filme filme) {
        filmes.put(filme.id(), filme);
    }
}
