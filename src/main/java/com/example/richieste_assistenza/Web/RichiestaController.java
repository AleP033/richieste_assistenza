package com.example.richieste_assistenza.Web;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;


import com.example.richieste_assistenza.Service.RichiestaService;
import com.example.richieste_assistenza.Model.Richiesta;

@RestController
@RequestMapping("/Richiesta")

public class RichiestaController {
    private final RichiestaService service;

    public RichiestaController(RichiestaService service){
        this.service = service;
    }

// GET lista delle richieste
@GetMapping
public List<Richiesta> visualizzaRichiesta(@RequestParam(required = false) Long id) {
    if (id != null) {
        return service.ricercaRichiesta(id);
    }
    return service.richiestePresenti();
}

// POST creazione della richiesta
@PostMapping
public ResponseEntity<Richiesta> creaRichiesta(@RequestBody Richiesta body){
    Richiesta nuovRichiesta = service.aggiungRichiesta(body);
    return ResponseEntity.created(URI.create("/Richiesta/" + nuovRichiesta.getId()))
                          .body(nuovRichiesta);
}
    
// PUT aggiornamento di una richiesta
@PutMapping("/{id}")
public ResponseEntity<Richiesta> aggiornaRichiesta(@PathVariable Long id, @RequestBody Richiesta body) {
    Richiesta richiestaAggiornata = service.aggiorna(id, body);
    return ResponseEntity.ok().body(richiestaAggiornata);
}

// .stream(): prende e scorre una lista tenendo solo determinati dati
// @RequestParam: legge i parametri dalla URL
// @RequestBody: converte il json in oggetto java
// @PathVariable: legge i valori dal percorso URL
// @ResponseEntity: stato della richiesta(200 Ok)
// URI.create: crea l'url della risorsa



}