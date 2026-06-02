package com.backendjava.backend_java.services;
import org.springframework.stereotype.Service;
import com.backendjava.backend_java.models.Produto;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutoService {

    // Lista em memória simulando o banco de dados
    private final List<Produto> listaProdutos = new ArrayList<>();

    public ProdutoService() {
        // Dados mockados iniciais
        listaProdutos.add(new Produto(1L, "Teclado Mecânico", 350.00));
        listaProdutos.add(new Produto(2L, "Mouse Gamer", 199.90));
        listaProdutos.add(new Produto(3L, "Monitor 144hz", 1200.00));
    }

    // Listar todos
    public List<Produto> listarTodos() {
        return listaProdutos;
    }

    // Criar novo produto
    public Produto salvar(Produto produto) {
        // Gera um ID incremental simples baseado no tamanho da lista
        produto.setId((long) (listaProdutos.size() + 1));
        listaProdutos.add(produto);
        return produto;
    }
}
