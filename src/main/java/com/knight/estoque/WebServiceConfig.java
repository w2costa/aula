package com.knight.estoque;

import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.knight.estoque.servicos.LivrosService;

import jakarta.xml.ws.Endpoint;

@Configuration
public class WebServiceConfig {

    // 1. Injeta o "SpringBus" (o barramento principal do CXF)
    @Autowired
    private Bus bus;

    // 2. Injeta o nosso Bean do Serviço (que o Spring criou no Passo 3)
    @Autowired
    private LivrosService livrosService;

    /**
     * Cria e publica o Endpoint SOAP.
     */
    @Bean
    public Endpoint endpoint() {
        // 3. Cria uma implementação de Endpoint
        EndpointImpl endpoint = new EndpointImpl(bus, livrosService);

        // 4. Publica o serviço em um endereço (URL)
        // O serviço estará disponível em: http://localhost:8080/ws/livros
        endpoint.publish("/livros"); 

        return endpoint;
    }
    
}
