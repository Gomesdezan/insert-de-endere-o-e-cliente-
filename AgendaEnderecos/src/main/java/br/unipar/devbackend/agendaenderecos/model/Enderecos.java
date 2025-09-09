package br.unipar.devbackend.agendaenderecos.model;

import jakarta.persistence.*;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.StringReader;

//definição de bibliotecas
@Getter
@Setter
@Entity
@ToString
@XmlRootElement(name = "xmlcep")
@XmlAccessorType (XmlAccessType.FIELD)

public class Enderecos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String cep;
    private String logradouro;
    private String complemento;
    private String bairro;
    private String localidade;
    private String uf;

    @ManyToOne
    private Cliente cliente;

    public static Enderecos unmarshalfromString (String xml) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(Enderecos.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();
        StringReader reader = new StringReader(xml);
        return (Enderecos) unmarshaller.unmarshal(reader);
    }
}
