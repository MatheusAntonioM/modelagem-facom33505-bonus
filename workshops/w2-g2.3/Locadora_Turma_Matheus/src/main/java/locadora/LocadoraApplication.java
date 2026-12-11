package locadora;

import locadora.adaptadores.RepositorioEmMemoria;
import locadora.nucleo.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LocadoraApplication {
    public static void main(String[] args) {
        SpringApplication.run(LocadoraApplication.class, args);
    }

    @Bean
    RepositorioDeFilmes repositorio() {
        var repositorio = new RepositorioEmMemoria();
        repositorio.salvar(new Filme(1, "Shrek", false));
        return repositorio;
    }

    @Bean
    AlugarFilme alugarFilme(RepositorioDeFilmes repositorio) {
        return new RegistrarLocacao(repositorio);
    }
}
