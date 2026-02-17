package br.com.alura.ScreeMatch;

import br.com.alura.ScreeMatch.model.DadosSerie;
import br.com.alura.ScreeMatch.service.ConsumoApi;
import br.com.alura.ScreeMatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// Implements CommandLineRunner - serve para o Spring rodar o que vai ser colocado no Run.
//Portanto run vai ser um novo psvm.
public class ScreeMatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreeMatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        // Var e uma variável vazia , não estabelecendo como string ou int.
        var consumoApi = new ConsumoApi();
        var json = consumoApi.obterDados("http://www.omdbapi.com/?t=gilmore+girls&Season=1&apikey=d9978c22"
        );
        System.out.println(json);
        ConverteDados converso = new ConverteDados();
        DadosSerie dados = converso.obterDados(json,DadosSerie.class);
        System.out.println(dados);
//        json = consumoApi.obterDados("https://coffee.alexflipnote.dev/random.json");
//        System.out.println(json);
        //teste

    }
}
