package entities;

import java.util.ArrayList;
import java.util.List;

public class Client {
    private static int nextId = 1;
    private int id;
    private String name;
    private String phone;
    private String email;
    private List<Pet> pets;

    public Client(String name, String phone, String email) {
        this.id = nextId++;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.pets = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Pet> getPets() { return pets; }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", pets=" + pets.size() +
                '}';
    }
}
