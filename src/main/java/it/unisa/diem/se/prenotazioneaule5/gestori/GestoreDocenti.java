/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazioneaule5.gestori;

import it.unisa.diem.se.prenotazioneaule5.entities.Docente;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * @class GestoreDocenti
 * @brief Gestisce la collezione dei docenti registrati nel sistema UniDesk.
 * 
 * Mantiene l'insieme dei docenti utilizzando un @c TreeSet per garantire 
 * l'ordinamento automatico basato sui criteri definiti nella classe  Docente
 * Implementa l'interfaccia Serializable per consentire la persistenza su file dello stato
 * 
 * @invariant docenti != null
 */

public class GestoreDocenti implements Serializable{
    /** @brief Insieme ordinato dei docenti registrati nel sistema. */
    private Set<Docente> docenti;
    
    
    /**
     * @brief Costruttore di default per la classe GestoreDocenti.
     * 
     * Inizializza la collezione interna dei docenti come un @c TreeSet vuoto.
     * 
     * @post @c docenti != null e la collezione è vuota.
     */
    
    public GestoreDocenti(){
        docenti = new TreeSet<>();
    }
    
    /**
     * @brief Aggiunge un nuovo docente alla collezione
     * 
     * Verifica la validità del docente e l'unicità della sua email istituzionale prima dell'inserimento
     * 
     * @pre  d != null 
     * @post Se l'operazione ha successo, il docente viene aggiunto alla collezione e il numero totale aumenta di 1
     * 
     * @param d l'oggetto Docente da aggiungere
     * @return DOCENTE_OK se l'aggiunta ha successo, EMAIL_DUPLICATA se l'email è già registrata
     * 
     */
    
    public EsitoDocente aggiungiDocente(Docente d){
        
        if(d == null) return null;
        for(Docente esistente : docenti){
                    if(esistente.getEmail().equalsIgnoreCase(d.getEmail().trim())){
                        return EsitoDocente.EMAIL_DUPLICATA;
                    }
                }
        docenti.add(d);
        return EsitoDocente.DOCENTE_OK;
    }
    
    /**
     * @brief Rimuove un docente esistente dalla collezione
     * 
     * @pre d != null
     * @post Se l'operazione ha successo, il docente viene rimosso dalla collezione
     * 
     * @param d l'oggetto Docente da rimuovere
     * @return docente rimosso, null se non è presente.
     * 
     */
    
    public Docente rimuoviDocente(Docente d){
        
        if(d == null) return null;
        boolean check = docenti.contains(d);
        if(check == false){
            return null;
        }else{
            docenti.remove(d);
        }
     
        return d;  
    }
    
    /**
     * @brief Modifica i dati anagrafici di un docente esistente
     * 
     * Aggiorna nome, cognome e/o email del docente specificato, verificando 
     * che la nuova email rispetti i vincoli di formato e unicità
     * 
     * @pre d != null && nome != null && cognome != null && email != null
     * @post Se l'operazione ha successo, la scheda del docente viene aggiornata con i nuovi valori
     * 
     * @param d il docente da modificare
     * @param nome nuovo nome del docente
     * @param cognome nuovo cognome del docente
     * @param email nuova email istituzionale del docente
     * @return DOCENTE_OK se la modifica ha successo, DOCENTE_INESISTENTE o EMAIL_DUPLICATA o DOCENTE_NULL in caso di errore 
     * 
     */
    
    
    public EsitoDocente modificaDocente(Docente d, String nome, String cognome, 
            String email){
        if(d == null) return EsitoDocente.DOCENTE_NULL;  
        if(!docenti.contains(d)) return EsitoDocente.DOCENTE_INESISTENTE;
        
            
        String newEmail = email.trim();
        if(!d.getEmail().equalsIgnoreCase(newEmail)){
            for(Docente esistente : docenti){
                if(esistente.getEmail().equalsIgnoreCase(newEmail)){
                    return EsitoDocente.EMAIL_DUPLICATA;
                }
            }
                
            }
            
            docenti.remove(d);
            d.setNome(nome.trim());
            d.setCognome(cognome.trim());
            d.setEmail(newEmail);
            docenti.add(d);
        
        return EsitoDocente.DOCENTE_OK;
    }
    
    /**
     * @brief Restituisce la lista completa dei docenti ordinata alfabeticamente.
     * 
     * @post Lo stato della collezione rimane invariato.
     * 
     * @return una List di oggetti Docente ordinata secondo i criteri della classe Docente
     */
    
    public List<Docente> listaOrdinata(){
        return new ArrayList<>(docenti);
    }
    
    /**
     * @brief Legge una stringa e confronta cognome o email del docente per capire quale
     * combacia
     * 
     * @param query stringa contenente cognome o email (controllo in implementazione)
     * @return docente che combacia con i parametri di ricerca
     */
    public List<Docente> ricercaDocente(String query){
        List<Docente> result = new ArrayList<>();
            if(query == null || query.trim().isEmpty()){
                return listaOrdinata();
            }
        String filter = query.trim().toLowerCase();
            for(Docente d : docenti){
                boolean matchCognome = d.getCognome().toLowerCase().contains(filter);
                boolean matchEmail = d.getEmail().toLowerCase().contains(filter);
                    if(matchCognome || matchEmail){
                        result.add(d);
                    }     
            }
        return result;
    }

    /**
     * @brief Restituisce una rappresentazione testuale del gestore e dei docenti contenuti
     * 
     * @post Lo stato dell'oggetto rimane invariato
     * 
     * @return stringa formattata con i dettagli del gestore
     */
    @Override
    public String toString() {
        return "GestoreDocenti{" + "docenti=" + docenti + '}';
    }
}
