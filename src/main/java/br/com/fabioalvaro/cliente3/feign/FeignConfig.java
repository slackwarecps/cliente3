package br.com.fabioalvaro.cliente3.feign;

import java.io.FileInputStream;
import java.security.KeyStore;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import feign.Client;

@Configuration
public class FeignConfig {


    @Value("${feign.ssl.keystore-path}")
    private String keystorePath;

    @Value("${feign.ssl.keystore-password}")
    private char[] keystorePassword;

    @Value("${feign.ssl.truststore-path}")
    private String truststorePath;

    @Value("${feign.ssl.truststore-password}")
    private char[] truststorePassword;


    
    @Bean
    public Client feignClient() throws Exception {
       // Configura o Keystore (seu certificado e chave privada)
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        keyStore.load(new FileInputStream(keystorePath), keystorePassword);

        KeyManagerFactory kmf = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        kmf.init(keyStore, keystorePassword);

        // Configura o Truststore (certificado do servidor)
        KeyStore trustStore = KeyStore.getInstance("PKCS12");
        trustStore.load(new FileInputStream(truststorePath), truststorePassword);

        TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        tmf.init(trustStore);

        // Cria o contexto SSL com os dois certificados
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(kmf.getKeyManagers(), tmf.getTrustManagers(), null);
        // Retorna um cliente do Feign que usa a configuração SSL
        return new feign.okhttp.OkHttpClient(new okhttp3.OkHttpClient.Builder()
               
                .sslSocketFactory(sslContext.getSocketFactory(), (X509TrustManager) tmf.getTrustManagers()[0])
                .hostnameVerifier((hostname, session) -> true) // CUIDADO: Isso ignora a validação do hostname
                .build());
    }
}
