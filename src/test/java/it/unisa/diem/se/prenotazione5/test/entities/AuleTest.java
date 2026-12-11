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
 *Verifica costruttore, getter e setter.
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
    public void CostruttoreInizializzaTuttiGliAttributiTest(){
        assertEquals("AB1234", aula.getId());
        assertEquals("Aula Magna", aula.getNome());
        assertEquals("E2", aula.getEdificio());
        assertEquals("1", aula.getPiano());
        assertEquals(100, aula.getCapienza());
    }
    
    @Test
    public void setIdTest(){
        aula.setId("CD5678");
        assertEquals("CD5678", aula.getId());
    }
    
    @Test
    public void setNomeTest(){
        aula.setNome("Aula P1");
        assertEquals("Aula P1", aula.getNome());
    }
    
    @Test
    public void setEdificioTest(){
        aula.setEdificio("F");
        assertEquals("F", aula.getEdificio());
    }
    
    @Test
    public void setPianoTest(){
        aula.setPiano("Terra");
        assertEquals("Terra", aula.getPiano());
    }
    
    @Test
    public void setCapienzaTest(){
        aula.setCapienza(200);
        assertEquals(200, aula.getCapienza());
    }
    
    @Test
    public void ogniSetterModificaSoloIlProprioAttributoTest(){
        aula.setNome("Aula P1");
        assertEquals("AB1234", aula.getId());
        assertEquals("Aula P1", aula.getNome());
        assertEquals("E2", aula.getEdificio());
        assertEquals("1", aula.getPiano());
        assertEquals(100, aula.getCapienza());
        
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
  
    @Test 
    public void toStringContieneDatiTest(){
        String s = aula.toString();
        assertTrue(s.contains("AB1234"));
        assertTrue(s.contains("Aula Magna"));
        assertTrue(s.contains("E2"));
        assertTrue(s.contains("1"));
        assertTrue(s.contains("100"));
    }
}
