package locadora.adaptadores;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.NoSuchElementException;
import locadora.nucleo.Filme;
import locadora.nucleo.RepositorioDeFilmes;

public class RepositorioEmArquivo implements RepositorioDeFilmes {
    private final Path pasta;

    public RepositorioEmArquivo(Path pasta) {
        this.pasta = pasta;
    }

    public Filme buscar(int id) {
        Path arquivo = pasta.resolve(id + ".txt");
        if (Files.notExists(arquivo)) {
            throw new NoSuchElementException("Exemplar não encontrado");
        }
        try {
            List<String> linhas = Files.readAllLines(arquivo);
            return new Filme(id, linhas.get(0), Boolean.parseBoolean(linhas.get(1)));
        } catch (IOException erro) {
            throw new UncheckedIOException(erro);
        }
    }

    public void salvar(Filme filme) {
        try {
            Path temporario = Files.createTempFile(pasta, "exemplar-", ".tmp");
            try {
                Files.write(temporario, List.of(filme.titulo(), String.valueOf(filme.estaAlugado())));
                Files.move(temporario, pasta.resolve(filme.id() + ".txt"),
                        StandardCopyOption.REPLACE_EXISTING);
            } finally {
                Files.deleteIfExists(temporario);
            }
        } catch (IOException erro) {
            throw new UncheckedIOException(erro);
        }
    }
}
