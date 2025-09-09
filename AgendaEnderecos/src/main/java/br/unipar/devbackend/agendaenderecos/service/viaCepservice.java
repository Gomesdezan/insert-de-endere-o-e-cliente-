package br.unipar.devbackend.agendaenderecos.service;
import br.unipar.devbackend.agendaenderecos.model.Enderecos;
import jakarta.xml.bind.JAXBException;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class viaCepservice {

        public Enderecos buscarcep(String cep) throws IOException, JAXBException {

            String url = "https://viacep.com.br/ws/" + cep + "/xml/";

            URL urlViaCep = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) urlViaCep.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader leitor = new BufferedReader(new InputStreamReader(connection.getInputStream(), "UTF-8"));
            StringBuilder resposta = new StringBuilder();
            String linha;

            while ((linha = leitor.readLine()) != null) {
                resposta.append(linha);
            }
            leitor.close();

            return Enderecos.unmarshalfromString(resposta.toString());// aqui retorna o XML como String
        }
}


