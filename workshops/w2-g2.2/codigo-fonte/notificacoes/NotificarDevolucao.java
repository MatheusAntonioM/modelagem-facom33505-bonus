package br.edu.ufu.biblioteca.notificacoes.internal;

import br.edu.ufu.biblioteca.emprestimos.LivroDevolvido;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class NotificarDevolucao {
    private final Set<Long> notificados = ConcurrentHashMap.newKeySet();

    @ApplicationModuleListener
    public void aoDevolver(LivroDevolvido evento) {
        System.out.println("Notificação: devolução " + evento.emprestimoId());
        notificados.add(evento.emprestimoId());
    }

    public boolean foiNotificado(Long id) {
        return notificados.contains(id);
    }
}
