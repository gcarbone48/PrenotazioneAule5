/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazione5.test.entities;
import it.unisa.diem.se.prenotazioneaule5.entities.Aula;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


/**
 *
 * @author antonio.cupo
 */

/**
 * @brief Test di unità per la classe Aula
 * 
* Verifica del contratto dei metodi equals e hashcode: due aule sono uguali se hanno lo 
* stesso codice identificativo.
* GestoreAule usa il codice come chiave di una HashMap, quindi questo contratto è fondamentale
* per il corretto funzionamento del sistema.
* 
*/ 


public class AuleTest {
    
    private Aula aula;
    
    @BeforeEach
    public void setup(){
        aula = new Aula("AB1234", "Aula Magna", "E2", "1", 100);
    }
    
    @Test 
    public void equalStessoCodiceAltriAttributiDiversiTest(){
        Aula stessoCodice = new Aula("AB1234", "Aula", "Nome", "3", 100);
        
        assertEquals(aula, stessoCodice);
        assertEquals(stessoCodice, aula);
        
    }
    
    @Test 
    public void equalCodiceDiversoTest(){
        Aula altroCodice = new Aula("AB9999", "Aula Magna", "E2", "1", 100);
        
        assertNotEquals(aula, altroCodice);
        
    }
    
    @Test 
    public void equalriflessivitaTest(){    
        assertEquals(aula, aula);
    }
    
    @Test 
    public void equalsConNullEAltriTipiTest(){
 
        assertFalse(aula.equals(null));
        assertFalse(aula.equals("AB1234"));
        
    }
    
    @Test 
    public void hashCodeCoerenteConEqualsTest(){
        Aula stessoCodice = new Aula("AB1234", "Altro", "X", "Y", 1);
        
        assertEquals(aula.hashCode(), stessoCodice.hashCode());
       
        
    }
    
    @Test 
    public void hashCodeStabileTest(){
        assertEquals(aula.hashCode(), aula.hashCode());     
    }
    
    @Test 
    public void usoIntHashSetTest(){
        Set<Aula> insieme = new HashSet<>();
        insieme.add(aula);
        insieme.add(new Aula("AB1234", "Duplicata", "Z", "0", 5));
        insieme.add(new Aula("CD5678", "Altra", "Z", "0", 5));
        
        assertEquals(2, insieme.size());
        assertTrue(insieme.contains(new Aula("AB1234", "", "", "", 0)));
    }
    
    @Test 
    public void usoComeValoreInMappaPerCodiceTest(){
        
        Map<String, Aula> mappa = new HashMap<>();
        mappa.put(aula.getId(), aula);
        
        assertSame(aula, mappa.get("AB1234"));
    }
  
}
