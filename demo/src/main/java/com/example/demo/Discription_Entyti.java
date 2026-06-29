package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Discription_Entyti {
    @Id
    @jakarta.persistence.GeneratedValue
    public Long id;
    public String discription;
    public String fileName;
    
}
