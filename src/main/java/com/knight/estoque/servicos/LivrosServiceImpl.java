package com.knight.estoque.servicos;

import java.util.List;

import org.springframework.stereotype.Service;

import com.knight.estoque.daos.LivroDAO;
import com.knight.estoque.modelos.Livro;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

// @Service: Marca esta classe como um Bean do Spring.
// O Spring vai criar e gerenciar esta classe para nós.
@Service
// @WebService: Desta vez, na implementação, usamos para "ligar"
// esta classe à interface que criamos.
@WebService(endpointInterface = "com.knight.estoque.servicos.LivrosService")
public class LivrosServiceImpl implements LivrosService {

    // @Override
    @WebMethod // Marca o método como uma operação do serviço
    public List<Livro> listarLivros() {
        LivroDAO livroDAO = obterDAO();
        return livroDAO.listarLivros();
    }

    private LivroDAO obterDAO() {
    return new LivroDAO();
    }

}
