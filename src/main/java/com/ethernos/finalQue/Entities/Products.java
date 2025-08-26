package com.ethernos.finalQue.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.concurrent.atomic.AtomicLong;

@Entity
@Table(name="products")
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Products {




    private static final AtomicLong counter = new AtomicLong(70000);
    @Id

    private String id;
    private String productName;
    private Integer quantity;
    private Double price;
    @Enumerated(EnumType.STRING)
    private Category category= Category.ALL;


    @ManyToOne()
    @JoinColumn(name = "user_id",referencedColumnName = "id")
    @JsonBackReference
    private User user;



    @PrePersist()

    public void generateid(){
        if(id== null){
            id= String.valueOf(counter.getAndIncrement());
        }
    }



//    @PrePersist
//    public void generateId() {
//        if (this.id == null) {
//            this.id = generateRandomId();
//        }
//    }
//
//    private String generateRandomId() {
//        Random random = new Random();
//        int number = 70000 + random.nextInt(30000); // generates a number between 70000–99999
//        return String.valueOf(number);
//    }


}
