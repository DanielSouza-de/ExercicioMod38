package br.com.dsouza.controller;

import java.io.Serializable;

import br.com.dsouza.model.Produto;
import br.com.dsouza.service.ProdutoService;

import javax.inject.Named;
import javax.faces.view.ViewScoped;
import javax.persistence.*;

@Named
@ViewScoped
public class ProdutoController
        implements Serializable {

    private Produto produto =
        new Produto();

    private ProdutoService service =
        new ProdutoService();

    public void salvar() {

        service.salvar(produto);

        produto = new Produto();

        System.out.println("Salvo!");
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
}