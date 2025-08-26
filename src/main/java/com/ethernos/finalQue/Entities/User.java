package com.ethernos.finalQue.Entities;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.processing.Generated;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {


    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)

    private Long id;

    @Column(name="fullName", nullable = false)
     @Size(min=3,max=100)
    private String fullName;
    @Size(min = 2,max=50)
    @Column(name="user_name", unique = true, nullable = false)
    private String username;
    @Email()
    @Column(name="user_email", unique = true, nullable = false)
    private String email;


    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{4,}$",
            message = "Password must be at least 8 characters long, contain 1 uppercase, 1 lowercase, 1 number, and 1 special character"
    )
    private String password;
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Phone number must be a valid 10-digit number starting with 6, 7, 8, or 9"
    )
    private String phoneNumber;
    @Embedded
     private Address address;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Products> products= new ArrayList<>();


    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void setProducts(List<Products> products) {
        this.products = products;
        for(Products p: products){
            p.setUser(this);
        }


    }

}
