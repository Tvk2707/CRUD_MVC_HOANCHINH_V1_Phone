package entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class manufacturer {
    @Id
    private Long id ;
    private String name;
@OneToMany(mappedBy = "manufacturer" ,cascade = CascadeType.ALL,orphanRemoval = true)
private List<phone> phones = new ArrayList<>();

    public manufacturer() {
    }

    public manufacturer(Long id, String name, List<phone> phones) {
        this.id = id;
        this.name = name;
        this.phones = phones;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<phone> getPhones() {
        return phones;
    }

    public void addPhones(phone phones) {
        this.phones.add(phones);
    }
    public void removePhones(phone phones) {
        this.phones.remove(phones);
    }
    @Override
    public String toString() {
        return "manufacturer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phones=" + phones +
                '}';
    }
}

