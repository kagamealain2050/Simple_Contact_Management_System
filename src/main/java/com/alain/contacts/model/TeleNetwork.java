package com.alain.contacts.model;

import javax.persistence.*;
import java.util.List;

@Entity
public class TeleNetwork {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String netname;
    
    @OneToMany(mappedBy = "network")
    private List<Contact> contacts;
    
    // Constructors
    public TeleNetwork() {}
    
    public TeleNetwork(String netname) {
        this.netname = netname;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNetname() {
        return netname;
    }
    
    public void setNetname(String netname) {
        this.netname = netname;
    }
    
    public List<Contact> getContacts() {
        return contacts;
    }
    
    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }
}
