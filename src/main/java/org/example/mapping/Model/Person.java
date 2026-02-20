package org.example.mapping.Model;
import jakarta.persistence.*;
@Entity
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fname;

    @OneToOne(mappedBy = "person")
    private Passport passport;

    public Passport getPassport() {
        return passport;
    }
    public void setPassport(Passport passport)
    {
        this.passport = passport;
    }

    public Long getId() {
        return id;
    }
    public Person()
    {

    }

    public void setId(Long id) {
        this.id = id;
    }

    public Person(Long id, String fname, String lname) {
        this.id = id;
        this.fname = fname;
        this.lname = lname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public String getFname() {
        return fname;
    }

    public String getLname() {
        return lname;
    }

    private String lname;
}
