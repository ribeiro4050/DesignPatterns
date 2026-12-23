package dio.spring.design_patterns.model;

import jakarta.persistence.*;
import dio.spring.design_patterns.model.Address;

@Entity
public class Client {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nome;

    @ManyToOne
    private Address address;

    public Long getId() {
        return id;
    }
    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}
