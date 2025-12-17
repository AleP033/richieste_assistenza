package com.example.richieste_assistenza.Model;

public class Richiesta {
    private Long id;
    private String titolo;
    private String descrizione;
    private String stato;
    private String dataCreazione;

    public Richiesta(String titolo, String descrizione, String stato, String dataCreazione ) {
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.stato = stato;
        this.dataCreazione = dataCreazione;
    }

    public Long getId(){
        return id;
    }
    public void setId (Long nuovoId){
        this.id = nuovoId;
    }
    public String getTitolo(){
        return titolo;
    }
    public void setTitolo(String nuovoTitolo){
        this.titolo = nuovoTitolo;
    }
    public String getDescrizione(){
        return descrizione;
    }
    public void setDescrizione(String nuovaDescrizione){
        this.descrizione = nuovaDescrizione;
    }
    public String getStato(){
        return stato;
    }
    public void setStato(String nuovoStato){
        this.stato = nuovoStato;
    }
    public String getDataCreazione(){
        return dataCreazione;
    }
    public void setDataCreazione(String nuovaDataCreazione){
        this.dataCreazione = nuovaDataCreazione;
    }
}

