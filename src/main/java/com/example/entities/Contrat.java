package com.example.entities;


import javax.persistence.*;
import javax.xml.crypto.Data;
import java.util.Date;

@Entity
@Table(name = "contrat")
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Temporal(TemporalType.DATE)
    private Date dateDebut;


    @Enumerated(EnumType.ORDINAL)
    private Statut statutOrdinal;

    @Enumerated(EnumType.STRING)
    private Statut statutString;


    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "assurance_id")
    private Assurance assurance;

    public Contrat() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Statut getStatutString() {
        return statutString;
    }

    public void setStatutString(Statut statutString) {
        this.statutString = statutString;
    }

    public Statut getStatutcontract() {
        return statutOrdinal;
    }

    public void setStatutcontract(Statut statutcontract) {
        this.statutOrdinal = statutcontract;
    }
}
