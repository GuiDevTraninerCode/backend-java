package com.backendjava.backend_java.controllers;
import org.springframework.web.bind.annotation.*;

import com.backendjava.backend_java.models.Produto;
import com.backendjava.backend_java.services.ProdutoService;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = "*") // Permite que seu Angular acesse a API sem problemas de CORS
public class ProdutoController {

    private final ProdutoService produtoService;

    // Injeção de dependência via construtor (Boa prática do Spring)
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // Endpoint GET: http://localhost:8080/api/produtos
    @GetMapping
    public List<Produto> obterTodos() {
        return produtoService.listarTodos();
    }

    // Endpoint POST: http://localhost:8080/api/produtos
    @PostMapping
    public Produto criarNovo(@RequestBody Produto produto) {
        return produtoService.salvar(produto);
    }
}