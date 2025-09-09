package br.unipar.devbackend.agendaenderecos.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.glassfish.jaxb.runtime.v2.runtime.output.SAXOutput;


import static jakarta.persistence.Persistence.createEntityManagerFactory;

public class EntityManagerUtil {
    private static EntityManagerFactory emf;
    private static EntityManager em;

    //ele é feito para fazer a requisições do banco de dados
    private EntityManagerUtil() {} //construtor vazio evitar instanciação interna

    public static EntityManagerFactory getEmf() {// cria a fabrica
        if (emf == null) {
            emf = createEntityManagerFactory("agendaenderecosPU");
            System.out.println("Conexão com o banco de dados estabelecida");
        }
        return emf;
    }

    public static void closeEmf() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println(" conexão encerrada com o banco de dados encerrada");
        }
    }

    public static EntityManager getEm() {
        if (em == null || !em.isOpen()) {
            em = emf.createEntityManager();
            System.out.println("EntityManager criado");
        }
        return em;
    }
}