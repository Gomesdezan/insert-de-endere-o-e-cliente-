package br.unipar.devbackend.agendaenderecos.dao;

import br.unipar.devbackend.agendaenderecos.model.Cliente;
import br.unipar.devbackend.agendaenderecos.model.Enderecos;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ClienteDAO {

    EntityManager em;

    public ClienteDAO (EntityManager em) {
        this.em =em;

    }

    public Cliente gravar(Cliente cliente){
        try {
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
            System.out.println("cliente gravado com sucesso!");
            return cliente;
        }catch(Exception ex){
            em.getTransaction().rollback();
            System.out.println("algo de errado, errado ao salvar " + ex.getMessage());
        }finally{
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManagerUtil closed");
            }
        }

        return null;
    }

    public Cliente editar(Cliente cliente){
        try {
            em.getTransaction().begin();
            em.merge(cliente);
            em.getTransaction().commit();
            System.out.println("cliente editado com sucesso");
            return cliente;
        }catch(Exception ex){
            em.getTransaction().rollback();
            System.out.println("algo de errado, errado ao editar " + ex.getMessage());
            return  null;
        }finally{
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManagerUtil closed");
            }

        }

    }

    public Cliente findByid(long id){
        return em.find(Cliente.class, id);
    }

    public List<Cliente> findBynome(String nome){
        return em.createQuery("SELECT t FROM Cliente t WHERE t.nome = :p_nome", Cliente.class)
                .setParameter("p_nome", nome).getResultList();
    }

    public List<Cliente> findAll(){
        return em.createQuery("SELECT t FROM Cliente t", Cliente.class).getResultList();
    }

    public Boolean delete(Cliente cliente){
        try {
            em.getTransaction().begin();
            em.remove(cliente);
            em.getTransaction().commit();
            System.out.println("cliente removido com sucesso!");
            return true;
        }catch(Exception ex){
            em.getTransaction().rollback();
            System.out.println("algo de errado, errado ao deletar " + ex.getMessage());
            return false;
        }finally{
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManagerUtil closed");
            }
        }
    }

}
