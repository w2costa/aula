package com.knight.estoque.servicos;

import java.util.List;

import com.knight.estoque.modelos.Livro;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

// @WebService diz ao JAX-WS que esta interface define um serviço web.
@WebService
public interface LivrosService {

    @WebMethod // Marca o método como uma operação do serviço
    public List<Livro> listarLivros();
    
}
