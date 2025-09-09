package br.unipar.devbackend.agendaenderecos.dao;

import br.unipar.devbackend.agendaenderecos.model.Enderecos;
import jakarta.persistence.EntityManager;

import java.util.List;

public class EnderecoDAO {

    EntityManager em;

    public EnderecoDAO (EntityManager em) {
        this.em =em;

    }

    public Enderecos gravar(Enderecos endereco){
        try {
            em.getTransaction().begin();
            em.persist(endereco);
            em.getTransaction().commit();
            System.out.println("Endereco gravado com sucesso!");
            return endereco;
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

    public Enderecos editar(Enderecos endereco){
        try {
            em.getTransaction().begin();
            em.merge(endereco);
            em.getTransaction().commit();
            System.out.println("endereco editado com sucesso");
            return endereco;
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

    public Enderecos findByid(long id){
        return em.find(Enderecos.class, id);
    }

    public List<Enderecos> findByCep(String cep){
        return em.createQuery("SELECT t FROM Enderecos t WHERE t.cep = :p_cep", Enderecos.class)
                .setParameter("p_cep", cep).getResultList();
    }

    public List<Enderecos> findAll(){
        return em.createQuery("SELECT t FROM Enderecos t", Enderecos.class).getResultList();
    }

    public Boolean delete(Enderecos endereco){
        try {
            em.getTransaction().begin();
            em.remove(endereco);
            em.getTransaction().commit();
            System.out.println("Endereco removido com sucesso!");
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
