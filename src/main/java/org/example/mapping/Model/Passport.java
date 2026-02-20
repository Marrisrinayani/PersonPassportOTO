package org.example.mapping.Model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Passport {

    @OneToOne(cascade = CascadeType.ALL)
    private Person person;

    public Person getPerson() {
        return person;
    }
    public void setPerson(Person person){
        this.person = person;
    }

    public Long getId() {
        return id;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public Passport(Long id, String passportNumber, Date releaseDate, Date expiryDate) {
        this.id = id;
        this.passportNumber = passportNumber;
        this.releaseDate = releaseDate;
        this.expiryDate = expiryDate;
    }
    public Passport()
    {

    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String passportNumber;
    private Date releaseDate;
    private Date expiryDate;
}
