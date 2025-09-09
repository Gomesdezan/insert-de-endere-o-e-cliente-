/*// Pacote onde essa classe está localizada
package br.unipar.devbackend.agendaenderecos;

// Importa a classe Cliente do pacote model
import br.unipar.devbackend.agendaenderecos.model.Cliente;
// Importa utilitário para gerenciar o EntityManager e o EntityManagerFactory
import br.unipar.devbackend.agendaenderecos.util.EntityManagerUtil;
// Importa a classe EntityManager, responsável pela manipulação de entidades JPA
import jakarta.persistence.EntityManager;

import java.util.ArrayList;  // Lista dinâmica do Java
import java.util.List;       // Interface para listas

// Classe principal
public class main2 {

    // Método main: ponto de entrada da aplicação
    public static void main (String[] args){

        // Apenas imprime "hello word" no console
        System.out.println("hello word");

        // Criação de um objeto do tipo Enderecos (não foi mostrado o import, suponho que seja uma entidade)
        Enderecos enderecos = new Enderecos();
        enderecos.setCep("85807450");
        enderecos.setLogradouro("Rua Fernando");
        enderecos.setComplemento("ape 24");
        enderecos.setBairro("coqueiral");
        enderecos.setLocalidade("cascavel");
        enderecos.setUf("SP");

        // Criação de um EntityManager (usado para interagir com o banco de dados via JPA)
        EntityManager em = EntityManagerUtil.getEm();
        try {
            em.getTransaction().begin(); // Inicia uma transação
            em.persist(enderecos);      // Persiste (salva) o objeto 'enderecos' no banco
            em.getTransaction().commit(); // Finaliza a transação com sucesso
        } catch (Exception ex) {
            em.getTransaction().rollback(); // Em caso de erro, desfaz a transação
            System.out.println("Erro ao criar um objeto: " + ex.getMessage());
        } finally {
            if (em.isOpen()) {
                em.close(); // Fecha o EntityManager se estiver aberto
                System.out.println("Entity fechado");
            }
            EntityManagerUtil.closeEmf(); // Fecha o EntityManagerFactory
        }

        // ----------------------------------------
        // BLOCO COMENTADO: ADICIONANDO ENDEREÇO A UM CLIENTE

        // Inicializa o EntityManagerFactory
        EntityManagerUtil.getEmf();

        // Cria um novo cliente
        Cliente cli = new Cliente();
        cli.setNome("Ruan Felipe");
        cli.setEmail("Ruanfelipe_22@hotmail.com");
        cli.setDate(Date.valueOf("1999-02-22")); // Define a data de nascimento

        // Cria e configura um endereço
        Enderecos end = new Enderecos();
        end.setCep("8458895");
        end.setLogradouro("Rua do lago");
        end.setComplemento("Casa");
        end.setBairro("coqueira");
        end.setLocalidade("Cascavel");
        end.setUf("Pr");
        end.setCliente(cli); // Associa o cliente ao endereço

        // Adiciona o endereço à lista de endereços do cliente
        cli.getEnderecos().add(end);

        // Persiste o cliente e seu endereço
        EntityManager em = EntityManagerUtil.getEm();
        try {
            em.getTransaction().begin(); // Inicia transação
            em.persist(cli);             // Salva o cliente (endereços são salvos em cascata, presumivelmente)
            em.getTransaction().commit(); // Finaliza transação
        } catch (Exception ex) {
            em.getTransaction().rollback(); // Desfaz transação se houver erro
            System.out.println("Erro ao persistir endereco: " + ex.getMessage());
        } finally {
            if (em.isOpen()) {
                em.close(); // Fecha o EntityManager
                System.out.println("EntityManager fechado");
            }
            EntityManagerUtil.closeEmf(); // Fecha o EntityManagerFactory
        }


        // ----------------------------------------
        // BLOCO COMENTADO: BUSCANDO CLIENTE E SEUS ENDEREÇOS

        // Inicializa o EntityManagerFactory
        EntityManagerUtil.getEmf();

        EntityManager em = EntityManagerUtil.getEm();
        // Busca cliente com id = 1
        Cliente cli = em.find(Cliente.class, 1);

        // Imprime informações do cliente
        System.out.println("Cliente: " + cli.getNome() +
                " Data Nascimento: " + cli.getEmail() + // (Possível erro: deveria ser data)
                " Email: " + cli.getEmail());
        System.out.println("");

        // Imprime os endereços associados ao cliente
        System.out.println("Enderecos do cliente " + cli.getNome());
        for (Enderecos end : cli.getEnderecos()) {
            System.out.printf("Cep: " + end.getCep() +
                    " Logradouro: " + end.getLogradouro() +
                    " Bairro: " + end.getBairro() +
                    " UF: " + end.getUf());
        }


        // ----------------------------------------
        // BLOCO COMENTADO: BUSCANDO TODOS OS CLIENTES

        EntityManagerUtil.getEmf();

        EntityManager em = EntityManagerUtil.getEm();
        List<Cliente> clientes = new ArrayList<>();

        // Consulta todos os clientes no banco de dados
        clientes = em.createQuery("SELECT t FROM Cliente t", Cliente.class).getResultList();

        // Imprime os dados dos clientes encontrados
        for (Cliente cliente : clientes) {
            System.out.println(cliente.getId() + " - " + cliente.getNome());
        }

        // Inicializa o EntityManagerFactory (fábrica de conexões JPA)
        EntityManagerUtil.getEmf();

        // Cria o EntityManager que será usado para interações com o banco de dados
        EntityManager em = EntityManagerUtil.getEm();

        // Busca o cliente com ID = 1 no banco de dados
        Cliente cliente = em.find(Cliente.class, 1);

        try {
        // Inicia uma transação
    em.getTransaction().begin();

    // Remove o cliente encontrado do banco de dados
    em.remove(cliente);

    // Finaliza a transação com sucesso
    em.getTransaction().commit();

        } catch (Exception ex) {
    // Em caso de erro, desfaz a transação
    em.getTransaction().rollback();
    System.out.println("Algo de errado deu errado: " + ex.getMessage());

        } finally {
    // Fecha o EntityManager se estiver aberto
    if (em.isOpen()) {
        em.close();
        System.out.println("EntityManager closed");
    }

    // Informa que o cliente foi removido
    System.out.println("Cliente removido: " + cliente.getNome());
}

// Fecha o EntityManagerFactory
EntityManagerUtil.closeEmf();


// --------------------------------------------------
// BLOCO COMENTADO: EDITAR CADASTRO DE CLIENTE
/*
EntityManagerUtil.getEmf(); // Inicializa o EntityManagerFactory

// Cria o EntityManager
EntityManager em = EntityManagerUtil.getEm();

// Busca o cliente com ID = 1
Cliente cliente = em.find(Cliente.class, 1);

// Exibe o e-mail atual do cliente
System.out.println("Email anterior do " + cliente.getNome() + ": " + cliente.getEmail());

// Altera o e-mail do cliente
cliente.setEmail("dezan123@gmail.com");

try {
    // Inicia uma transação
    em.getTransaction().begin();

    // Atualiza (merge) o cliente no banco de dados
    em.merge(cliente);

    // Finaliza a transação com sucesso
    em.getTransaction().commit();

} catch (Exception ex) {
    // Em caso de erro, desfaz a transação
    em.getTransaction().rollback();
    System.out.println("Algo de errado deu errado: " + ex.getMessage());

} finally {
    // Fecha o EntityManager se ainda estiver aberto
    if (em.isOpen()) {
        em.close();

        // Exibe o novo e-mail do cliente
        System.out.println("Email novo do " + cliente.getNome() + ": " + cliente.getEmail());
    }
}

        // Fecha o EntityManagerFactory
        EntityManagerUtil.closeEmf();



    }
}


     /*   //EntityManagerUtil.getEmf();
        /*System.out.println("hello word");

        Enderecos enderecos = new Enderecos();
        enderecos.setCep("85807450");
        enderecos.setLogradouro("Rua Fernando");
        enderecos.setComplemento("ape 24");
        enderecos.setBairro("coqueiral");
        enderecos.setLocalidade("cascavel");
        enderecos.setUf("SP");

        EntityManager em = EntityManagerUtil.getEm();
        try{
            em.getTransaction().begin();//inicia a ação
            em.persist(enderecos);
            em.getTransaction().commit();// finaliza
        }catch(Exception ex){
            em.getTransaction().rollback();
            System.out.println("Erro ao criar um objeto: "+ex.getMessage());
        }finally{
            if(em.isOpen()){
                em.close();
                System.out.println("Entity fechado");
            }
            EntityManagerUtil.closeEmf();
        }*/

// adicionando endereço a cliente
        /*EntityManagerUtil.getEmf();

        Cliente cli = new Cliente();


        cli.setNome("Ruan Felipe");
        cli.setEmail("Ruanfelipe_22@hotmail.com");
        cli.setDate(Date.valueOf("1999-02-22"));


        Enderecos end = new Enderecos();

        end.setCep("8458895");
        end.setLogradouro("Rua do lago");
        end.setComplemento("Casa");
        end.setBairro("coqueira");
        end.setLocalidade("Cascavel");
        end.setUf("Pr");
        end.setCliente(cli);

        cli.getEnderecos().add(end);

        EntityManager em = EntityManagerUtil.getEm();
        try{
            em.getTransaction().begin();
            em.persist(cli);
            em.getTransaction().commit();

        } catch(Exception ex){
            em.getTransaction().rollback();
            System.out.println("Erro ao persistir endereco" + ex.getMessage());
        }finally {
            if (em.isOpen()) {
                em.close();
                System.out.println("EntityManager fechado");
            }
            EntityManagerUtil.closeEmf();
        }*/

// buscando cliente e endereço
       /* EntityManagerUtil.getEmf();
        EntityManager em = EntityManagerUtil.getEm();
        Cliente cli = em.find(Cliente.class,1);

        System.out.println("Cliente: " + cli.getNome() +
                " Data Nascimento: " + cli.getEmail() +
                " Email: " + cli.getEmail());
        System.out.println("");

        System.out.println("Enderecos do cliente " + cli.getNome());
        for(Enderecos end : cli.getEnderecos()){
            System.out.printf("Cep: " + end.getCep() +
                    "Logradouro: " + end.getLogradouro() +
                    "Bairro: " + end.getBairro() +
                    "UF" + end.getUf());

        }

        //procurando todos
        EntityManagerUtil.getEmf();

        EntityManager em = EntityManagerUtil.getEm();
        List<Cliente> clientes = new ArrayList<>();
        clientes = em.createQuery("SELECT t FROM Cliente t", Cliente.class).getResultList();

        for(Cliente cliente : clientes){
        System.out.println( cliente.getId() + "-" + cliente.getNome() );
        }

        // Inicia a fábrica de EntityManagers (cria a conexão com o banco)
EntityManagerUtil.getEmf();

// ========== TRABALHANDO COM ENDEREÇOS ==========

// Cria um objeto Enderecos em memória
Enderecos enderecos = new Enderecos();
// Define o CEP
enderecos.setCep("123");
// Define o logradouro (rua)
enderecos.setLogradouro("Rua jose");
// Define o bairro
enderecos.setBairro("Bairro jose");
// Define o complemento
enderecos.setComplemento("Complemento jose");
// Define a cidade/localidade
enderecos.setLocalidade("cvel");
// Define o estado/UF
enderecos.setUf("PR");

// Cria o DAO de endereço, responsável por salvar/buscar no banco
EnderecoDAO dao = new EnderecoDAO(EntityManagerUtil.getEm());

// Grava (salva) o objeto endereço no banco de dados (INSERT)
dao.gravar(enderecos);

// Busca todos os endereços que tenham o CEP "123"
List<Enderecos> endereco = dao.findByCep("123");

// Percorre os endereços encontrados e imprime os dados no console
for(Enderecos end: endereco){
    System.out.println("CEP " + end.getCep() +
            " logradouro: " + end.getLogradouro() +
            " Bairro: " + end.getBairro() +
            " localidade: " + end.getLocalidade() +
            "/" + end.getUf());
}

// Fecha a fábrica de EntityManagers (desconecta do banco)
EntityManagerUtil.closeEmf();


// ========== TRABALHANDO COM CLIENTES ==========

// Reabre a fábrica de EntityManagers (nova conexão)
EntityManagerUtil.getEmf();

// Cria o DAO de cliente, responsável por salvar/buscar no banco
ClienteDAO daoCliente = new ClienteDAO(EntityManagerUtil.getEm());

// Busca todos os clientes no banco (SELECT * FROM cliente)
List<Cliente> clientes = daoCliente.findAll();

// Percorre os clientes encontrados e imprime os dados no console
for(Cliente c : clientes){
    System.out.println("Nome: " + c.getNome() +
            " Data: " + c.getDate() +
            " Email: " + c.getEmail());
}

// Cria um novo objeto cliente em memória
Cliente cliente = new Cliente();
// Define o nome do cliente
cliente.setNome("gomes");
// Define o e-mail do cliente
cliente.setEmail("gomes12@gmail.com");
// Define a data (cuidado: esse construtor de Date é obsoleto)
// Melhor usar LocalDate, mas aqui fica como exemplo
cliente.setDate(new Date("2025/10/10"));

// Cria outro DAO de cliente para salvar o novo cliente
ClienteDAO dao2 = new ClienteDAO(EntityManagerUtil.getEm());
// Salva (grava) o cliente no banco de dados (INSERT)
dao2.gravar(cliente);

// Fecha a fábrica de EntityManagers (encerra conexão com banco)
EntityManagerUtil.closeEmf();

        */