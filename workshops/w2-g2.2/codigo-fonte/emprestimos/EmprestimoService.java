package br.edu.ufu.biblioteca.emprestimos.internal;

import br.edu.ufu.biblioteca.catalogo.Catalogo;
import br.edu.ufu.biblioteca.emprestimos.EmprestimoRealizado;
import br.edu.ufu.biblioteca.emprestimos.LivroDevolvido;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmprestimoService {
    private final Catalogo catalogo;
    private final EmprestimoRepository repositorio;
    private final PoliticaEmprestimo politica;
    private final ApplicationEventPublisher publisher;

    EmprestimoService(Catalogo catalogo, EmprestimoRepository repositorio,
                      PoliticaEmprestimo politica, ApplicationEventPublisher publisher) {
        this.catalogo = catalogo;
        this.repositorio = repositorio;
        this.politica = politica;
        this.publisher = publisher;
    }

    @Transactional
    public Long emprestar(Long alunoId, Long livroId) {
        long ativos = repositorio.countByAlunoIdAndAtivoTrue(alunoId);
        boolean disponivel = catalogo.estaDisponivel(livroId);
        politica.validar(ativos, disponivel);
        catalogo.reservar(livroId);
        Emprestimo emprestimo = new Emprestimo(alunoId, livroId);
        repositorio.save(emprestimo);
        publisher.publishEvent(new EmprestimoRealizado(emprestimo.getId()));
        return emprestimo.getId();
    }

    @Transactional
    public void devolver(Long emprestimoId) {
        Emprestimo emprestimo = repositorio.findById(emprestimoId).orElseThrow();
        emprestimo.devolver();
        catalogo.liberar(emprestimo.getLivroId());
        repositorio.save(emprestimo);
        publisher.publishEvent(new LivroDevolvido(emprestimo.getId()));
    }
}
