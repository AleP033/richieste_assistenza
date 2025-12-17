package com.example.richieste_assistenza.Service;

import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
import java.util.List;
import java.util.ArrayList;
import com.example.richieste_assistenza.Model.Richiesta;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

@Service
public class RichiestaService {
 private List<Richiesta> listaRichieste = new ArrayList<>();
    // id autoincrementale
    private final AtomicLong sequenza = new AtomicLong(0);  
    // visualizzo tutte le richieste presenti nella listaRichieste
    public List<Richiesta> richiestePresenti(){
        return new ArrayList<>(listaRichieste);

    } 
    // inserimento di una nuova richiesta(POST)
    public Richiesta aggiungRichiesta(Richiesta nuovaRichiesta){
        long id = sequenza.incrementAndGet();
        nuovaRichiesta.setId(id);
        listaRichieste.add(nuovaRichiesta);
        return nuovaRichiesta;
    }

    // visualizzo una ricerca filtrandola per id
    public List<Richiesta> ricercaRichiesta(Long id){
        List<Richiesta> risultati = new ArrayList<>();
        risultati = listaRichieste.stream()
                    .filter(richiesta -> richiesta.getId().equals(id))
                    .collect(Collectors.toList()); // colleziona i risultati nella lista filtrata
        return risultati;

    }

    // metodo per aggiornare una richiesta(PUT)
    public Richiesta aggiorna(Long id, Richiesta richiestaAggiornata){
        return listaRichieste.stream()
              .filter(richiesta -> richiesta.getId().equals(id))
              .findFirst()
              .map(richiestaDaAggiornare -> {
                richiestaDaAggiornare.setTitolo(richiestaAggiornata.getTitolo());
                richiestaDaAggiornare.setDescrizione(richiestaAggiornata.getDescrizione());
                richiestaDaAggiornare.setStato(richiestaAggiornata.getStato());
                richiestaDaAggiornare.setDataCreazione(richiestaAggiornata.getDataCreazione());
                return richiestaDaAggiornare;
              })
             .orElseThrow(() -> new NoSuchElementException("Richiesta con id: " + id + " non trovata"));

    }


    
}
