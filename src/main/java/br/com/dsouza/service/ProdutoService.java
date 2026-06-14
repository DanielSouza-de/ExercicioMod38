package br.com.dsouza.service;

import br.com.dsouza.model.Produto;
import br.com.dsouza.repository.ProdutoRepository;

public class ProdutoService {

    ProdutoRepository repository =
        new ProdutoRepository();

    public void salvar(Produto produto) {

        if(produto.getPreco() <= 0) {
            throw new RuntimeException(
                "Preço deve ser maior que zero");
        }

        repository.salvar(produto);
    }
}