package locadora;

import java.nio.file.Path;
import locadora.adaptadores.RepositorioEmArquivo;
import locadora.adaptadores.RepositorioEmMemoria;
import locadora.nucleo.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class RegistrarLocacaoTest {
    @TempDir
    Path pasta;

    @Test
    void impedeSegundoAluguelDoMesmoExemplar() {
        // Atividade 2: troque new RepositorioEmMemoria() por new RepositorioEmArquivo(pasta).
        RepositorioDeFilmes repositorio = new RepositorioEmMemoria();
        repositorio.salvar(new Filme(1, "Shrek", false));
        AlugarFilme alugar = new RegistrarLocacao(repositorio);

        assertDoesNotThrow(() -> alugar.executar(1));
        assertTrue(repositorio.buscar(1).estaAlugado());
        assertThrows(FilmeJaAlugadoException.class, () -> alugar.executar(1));
    }

    // Atividade para casa (W#2.3): dois exemplares de Shrek — aluguel por exemplar, não por título.
    @Test
    void alugaSegundoExemplarQuandoPrimeiroEstaAlugado() {
        RepositorioDeFilmes repositorio = new RepositorioEmMemoria();
        repositorio.salvar(new Filme(1, "Shrek", false));
        repositorio.salvar(new Filme(2, "Shrek", false));
        AlugarFilme alugar = new RegistrarLocacao(repositorio);

        // 1) aluga o exemplar 1
        assertDoesNotThrow(() -> alugar.executar(1));
        assertTrue(repositorio.buscar(1).estaAlugado(), "exemplar 1 deve ficar alugado");
        assertFalse(repositorio.buscar(2).estaAlugado(), "exemplar 2 deve continuar disponível");

        // 2) o sistema recusa alugar o exemplar 1 novamente
        assertThrows(FilmeJaAlugadoException.class, () -> alugar.executar(1));
        assertFalse(repositorio.buscar(2).estaAlugado(), "recusa do 1 não pode afetar o exemplar 2");

        // 3) alugar o exemplar 2 funciona
        assertDoesNotThrow(() -> alugar.executar(2));
        assertTrue(repositorio.buscar(2).estaAlugado(), "exemplar 2 alugado com sucesso");
    }
}
