package br.unipar.devbackend.agendaenderecos;

import br.unipar.devbackend.agendaenderecos.model.Enderecos;
import br.unipar.devbackend.agendaenderecos.service.viaCepservice;
import jakarta.xml.bind.JAXBException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;



public class MainViacep {
    public static void main(String[] args) throws IOException, JAXBException {
        String cep = "85807450"; //Cep que está buscando

        viaCepservice viacep = new viaCepservice();
        Enderecos endereco =(viacep.buscarcep(cep));

        System.out.println("CEP: " + endereco.getCep()+
                "logradouro: " + endereco.getLogradouro() +
                "Bairro: "+endereco.getBairro() +
                "localidade: " + endereco.getLocalidade()+ "/"+ endereco.getUf());

        //validar e buscar um cep qrq, verificar se ele existe no banco, se existir pede pra add um cliente pra ele
        // se não existir um cep no banco grava o novo cep e pede para adicionar um cliente

    }

}
