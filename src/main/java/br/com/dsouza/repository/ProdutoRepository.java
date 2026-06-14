package br.com.dsouza.repository;

import br.com.dsouza.model.Produto;
import br.com.dsouza.util.JPAUtil;

import javax.persistence.EntityManager;

public class ProdutoRepository {

    public void salvar(Produto produto) {

        EntityManager em =
            JPAUtil.getEntityManager();

        em.getTransaction().begin();

        em.persist(produto);

        em.getTransaction().commit();

        em.close();
    }
}