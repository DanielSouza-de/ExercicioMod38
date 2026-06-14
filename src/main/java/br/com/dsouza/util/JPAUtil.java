package br.com.dsouza.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {

    private static EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("vendasPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}