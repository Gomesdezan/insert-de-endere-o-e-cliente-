package br.unipar.devbackend.agendaenderecos;

import br.unipar.devbackend.agendaenderecos.dao.ClienteDAO;
import br.unipar.devbackend.agendaenderecos.dao.EnderecoDAO;
import br.unipar.devbackend.agendaenderecos.model.Cliente;
import br.unipar.devbackend.agendaenderecos.model.Enderecos;
import br.unipar.devbackend.agendaenderecos.service.viaCepservice;
import br.unipar.devbackend.agendaenderecos.util.EntityManagerUtil;
import jakarta.persistence.EntityManager;

import jakarta.xml.bind.JAXBException;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Inicializa a fábrica e o EntityManager corretamente
        EntityManager em = EntityManagerUtil.getEmf().createEntityManager();

        ClienteDAO clienteDAO = new ClienteDAO(em);
        EnderecoDAO enderecoDAO = new EnderecoDAO(em);
        viaCepservice viaCepService = new viaCepservice();

        System.out.println("=== Sistema de Cadastro de Clientes e Endereços ===");

        System.out.print("Informe o CEP do endereço: ");
        String cep = scanner.nextLine().replaceAll("\\D", ""); // remove caracteres não numéricos

        // Verifica se o CEP já existe no banco
        List<Enderecos> enderecosExistentes = enderecoDAO.findByCep(cep);

        Enderecos enderecoParaAssociar = null;

        if (!enderecosExistentes.isEmpty()) {
            // CEP encontrado no banco
            System.out.println("CEP encontrado no banco de dados.");
            enderecoParaAssociar = enderecosExistentes.get(0); // pega o primeiro endereço
        } else {
            // CEP não encontrado no banco, busca na API ViaCEP
            System.out.println("CEP não encontrado no banco. Consultando a API ViaCEP...");

            try {
                enderecoParaAssociar = viaCepService.buscarcep(cep);
                if (enderecoParaAssociar != null) {
                    enderecoDAO.gravar(enderecoParaAssociar);
                    System.out.println("Novo endereço cadastrado no banco com sucesso!");
                } else {
                    System.out.println("Erro: Não foi possível recuperar os dados do CEP.");
                    return;
                }
            } catch (IOException | JAXBException ex) {
                System.out.println("Erro ao consultar a API ViaCEP: " + ex.getMessage());
                return;
            }
        }

        // Cadastro do cliente associado ao endereço
        System.out.print("Informe o nome do cliente: ");
        String nome = scanner.nextLine();

        System.out.print("Informe o email do cliente: ");
        String email = scanner.nextLine();

        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        cliente.setEmail(email);
        cliente.setDate(new Date());

        // Associa cliente ao endereço
        enderecoParaAssociar.setCliente(cliente);
        cliente.getEnderecos().add(enderecoParaAssociar);

        // Grava o cliente no banco
        Cliente clienteGravado = clienteDAO.gravar(cliente);

        if (clienteGravado != null) {
            System.out.println("Cliente cadastrado com sucesso!");
            System.out.println(clienteGravado);
        } else {
            System.out.println("Erro ao cadastrar o cliente.");
        }

        // Fecha recursos
        scanner.close();
        if (em.isOpen()) em.close();
        EntityManagerUtil.closeEmf();
    }
}
