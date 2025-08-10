package br.com.fabioalvaro.cliente3.controller;



import br.com.fabioalvaro.cliente3.feign.OlamundoClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MtlsController {

    private final OlamundoClient olamundoClient;

    @Autowired
    public MtlsController(OlamundoClient olamundoClient) {
        this.olamundoClient = olamundoClient;
    }

    @GetMapping("/testaServer")
    public String testaServer() {
        System.out.println("Chamando o servidor... Prepare-se para o mTLS!");
        return "Resposta do servidor: " + olamundoClient.getOlamundo();
    }
}