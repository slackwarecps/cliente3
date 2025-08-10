package br.com.fabioalvaro.cliente3.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

// O 'name' é o nome do cliente. O 'url' é a URL base do servidor que queremos acessar.
@FeignClient(name = "olamundo-server", url = "https://localhost:8443")
public interface OlamundoClient {

    @GetMapping("/olamundo")
    String getOlamundo();
}