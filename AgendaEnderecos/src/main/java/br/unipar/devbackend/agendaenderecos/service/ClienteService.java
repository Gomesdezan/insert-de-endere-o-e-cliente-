package br.unipar.devbackend.agendaenderecos.service;

import br.unipar.devbackend.agendaenderecos.dao.ClienteDAO;
import br.unipar.devbackend.agendaenderecos.dao.EnderecoDAO;
import br.unipar.devbackend.agendaenderecos.model.Cliente;
import br.unipar.devbackend.agendaenderecos.model.Enderecos;
import br.unipar.devbackend.agendaenderecos.util.EntityManagerUtil;
import jakarta.persistence.EntityManager;

import java.io.IOException;
import jakarta.xml.bind.JAXBException;
import java.util.List;

public class ClienteService {

    private final EntityManager em;
    private final ClienteDAO clienteDAO;
    private final EnderecoDAO enderecoDAO;
    public final viaCepservice viaCepService;

    public ClienteService() {
        this.em = EntityManagerUtil.getEm();
        this.clienteDAO = new ClienteDAO(em);
        this.enderecoDAO = new EnderecoDAO(em);
        this.viaCepService = new viaCepservice();
    }

    // Criar cliente com endereço via CEP
    public Cliente criarClienteComEndereco(String nome, String email, String cep) {
        try {
            Cliente cliente = new Cliente();
            cliente.setNome(nome);
            cliente.setEmail(email);
            cliente.setDate(new java.util.Date());

            Enderecos endereco = viaCepService.buscarcep(cep);
            endereco.setCliente(cliente);
            cliente.getEnderecos().add(endereco);

            return clienteDAO.gravar(cliente);
        } catch (IOException | JAXBException ex) {
            System.out.println("Erro ao buscar CEP: " + ex.getMessage());
            return null;
        }
    }

    // Buscar cliente por nome
    public List<Cliente> buscarClientePorNome(String nome) {
        return clienteDAO.findBynome(nome);
    }

    // Buscar cliente por CEP
    public List<Cliente> buscarClientePorCep(String cep) {
        List<Enderecos> enderecos = enderecoDAO.findByCep(cep);
        return enderecos.stream().map(Enderecos::getCliente).toList();
    }

    // Editar cliente
    public Cliente editarCliente(Cliente cliente) {
        return clienteDAO.editar(cliente);
    }

    // Deletar cliente
    public boolean deletarCliente(Cliente cliente) {
        return clienteDAO.delete(cliente);
    }

    // Listar todos os clientes
    public List<Cliente> listarTodos() {
        return clienteDAO.findAll();
    }
}
