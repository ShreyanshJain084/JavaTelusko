package com.shreyansh;

import jakarta.persistence.*;

import java.util.List;


//We have three different layers:class name,entity name,Table name
//Table name is derived from the entity name and the entity name is derived from the class name by default
//We can change the calss name which affect the entity name which will eentually affect the Table name
//but what if we want to change the entity name without even changing the class name:
//@Entity(name="alien_table")
//but what if we just want to change the table name without changing the entity name:
//@Table(name="alien_table")
@Entity
public class Alien
{
    @Id
    private int aid;
    //To change the column name:
    //@Column(name="alien_name")
    private String aname;

    //@Transient->this annotation implies that this field will not be stored in the database
    //Sometimes we want certain fields to be there for the processing but we do not want to store that in the database and that is why Transient is used
    String tech;

    //After creating the Laptop as an Entity:
//    @OneToOne
//    private Laptop laptop;

//    @OneToMany(mappedBy = "alien")//Hey Alien you do not map it because Alien is creating a new Table but we are saying it that hey you do not do that,it is already done by the Laptop
//    private List<Laptop> laptops;

    //Many-to-Many:
//    @ManyToMany
//    private List<Laptop> laptops;

    //Eager fetching and lazy fetching:
    @OneToMany
    private List<Laptop>laptops;
    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public String getAname() {
        return aname;
    }

    public void setAname(String aname) {
        this.aname = aname;
    }

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }

//    @Override
//    public String toString() {
//        return "Alien{" +
//                "aid=" + aid +
//                ", aname='" + aname + '\'' +
//                ", tech='" + tech + '\'' +
//                '}';
//    }


    //After creating the Laptop as an Entity:
    //For One-to-One:
//    public Laptop getLaptop() {
//        return laptop;
//    }
//
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }
//
//    @Override
//    public String toString() {
//        return "Alien{" +
//                "aid=" + aid +
//                ", aname='" + aname + '\'' +
//                ", tech='" + tech + '\'' +
//                ", laptop=" + laptop +
//                '}';
//    }

    //For One-to-Many:
    public List<Laptop> getLaptops() {
        return laptops;
    }
    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }
    @Override
    public String toString() {
        return "Alien{" +
                "aid=" + aid +
                ", aname='" + aname + '\'' +
                ", tech='" + tech + '\'' +
                ", laptops=" + laptops +
                '}';
    }
}
