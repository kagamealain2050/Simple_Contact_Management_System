package com.alain.contacts.model;


import javax.persistence.*;

@Entity
public class Contact {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String name;
    private String phone;
    
    @ManyToOne
    @JoinColumn(name = "net_id")
    private TeleNetwork network;
    
    // Constructors
    public Contact() {}
    
    public Contact(String name, String phone, TeleNetwork network) {
        this.name = name;
        this.phone = phone;
        this.network = network;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public TeleNetwork getNetwork() {
        return network;
    }
    
    public void setNetwork(TeleNetwork network) {
        this.network = network;
    }
}
