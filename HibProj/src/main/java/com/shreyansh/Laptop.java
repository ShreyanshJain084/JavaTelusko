package com.shreyansh;


import jakarta.persistence.*;

import java.util.List;

//@Embeddable
//@Embeddable is a JPA annotation used to define a class whose fields can be embedded inside another entity, rather than being stored in a separate table.
//@Embeddable Properties:
//No separate table
//No primary key required
//Cannot exist independently
//Embedded into another entity
//for relationships:
@Entity
public class Laptop
{
    //for relationships:
    @Id
    private int lid;
    private String brand;
    private String Model;
    private int ram;

    //One-to-One relationship(Using a reference(foreign key) of alien table in the Laptop table:
    //One-to-One relationship from alien side means Many-to-One relationship from the Laptop side
//    @ManyToOne
//    private Alien alien;

    //Many-to-Many:
//    @ManyToMany(mappedBy = "laptops")
//    private List<Alien>aliens;
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public String getModel() {
        return Model;
    }

    public void setModel(String model) {
        Model = model;
    }

//    @Override
//    public String toString() {
//        return "Laptop{" +
//                "brand='" + brand + '\'' +
//                ", Model='" + Model + '\'' +
//                ", ram=" + ram +
//                '}';
//    }

    //After making this class as an @Entity:

    public int getLid() {
        return lid;
    }

    public void setLid(int lid) {
        this.lid = lid;
    }

//    @Override
//    public String toString() {
//        return "Laptop{" +
//                "lid=" + lid +
//                ", brand='" + brand + '\'' +
//                ", Model='" + Model + '\'' +
//                ", ram=" + ram +
//                '}';
//    }

    //After One-to-One relationship(Using a reference(foreign key) of alien table in the Laptop table


//    public Alien getAlien() {
//        return alien;
//    }
//
//    public void setAlien(Alien alien) {
//        this.alien = alien;
//    }
//
//    @Override
//    public String toString() {
//        return "Laptop{" +
//                "lid=" + lid +
//                ", brand='" + brand + '\'' +
//                ", Model='" + Model + '\'' +
//                ", ram=" + ram +
//                '}';
//    }

    //After Many-to-Many:

//    public List<Alien> getAliens() {
//        return aliens;
//    }
//
//    public void setAliens(List<Alien> aliens) {
//        this.aliens = aliens;
//    }

    @Override
    public String toString() {
        return "Laptop{" +
                "lid=" + lid +
                ", brand='" + brand + '\'' +
                ", Model='" + Model + '\'' +
                ", ram=" + ram +
                '}';
    }
}
