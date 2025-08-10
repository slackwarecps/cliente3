package br.com.fabioalvaro.cliente3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class Cliente3Application {

	public static void main(String[] args) {
		SpringApplication.run(Cliente3Application.class, args);
	}

}
