package locadora.adaptadores;

import java.util.NoSuchElementException;
import locadora.nucleo.AlugarFilme;
import locadora.nucleo.FilmeJaAlugadoException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class LocacaoController {
    private final AlugarFilme alugarFilme;

    public LocacaoController(AlugarFilme alugarFilme) {
        this.alugarFilme = alugarFilme;
    }

    @PostMapping("/locacoes")
    public ResponseEntity<String> alugar(@RequestBody Pedido pedido) {
        try {
            alugarFilme.executar(pedido.filmeId());
            return ResponseEntity.status(201).body("Locação registrada");
        } catch (FilmeJaAlugadoException erro) {
            return ResponseEntity.status(409).body(erro.getMessage());
        } catch (NoSuchElementException erro) {
            return ResponseEntity.status(404).body(erro.getMessage());
        }
    }

    public record Pedido(int filmeId) {}
}
