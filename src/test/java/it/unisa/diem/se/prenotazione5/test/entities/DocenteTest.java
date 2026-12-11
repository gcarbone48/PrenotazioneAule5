/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazione5.test.entities;

import it.unisa.diem.se.prenotazioneaule5.entities.Docente;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
/**
 *
 * @author antonio.cupo
 */


/**
 * @brief Test di unità per la classe Docente
 * 
 * Verifica costruttore, getter e setter.
* Verifica del contratto dei metodi equals e hashcode: identità basata su email, case insensitive.
* 
* GestoreDocenti usa un ordinamento naturale basato su cognome, nome ed email per mostrare l'elenco
* in ordine alfabetico. 
*/ 

public class DocenteTest {
    
    private Docente rossi;
    
    @BeforeEach
    public void setup(){
        rossi = new Docente("m.rossi@unisa.it", "Mario", "Rossi");
    }
    
    @Test 
    public void CostruttoreInizializzaTuttiGliAttributiTest(){
        assertEquals("m.rossi@unisa.it", rossi.getEmail());
        assertEquals("Mario", rossi.getNome());
        assertEquals("Rossi", rossi.getCognome());
    }
    
    @Test
    public void setEmailTest(){
        rossi.setEmail("mario.rossi@unisa.it");
        assertEquals("mario.rossi@unisa.it", rossi.getEmail());
    }
    
    @Test
    public void setNomeTest(){
        rossi.setNome("Luca");
        assertEquals("Luca", rossi.getNome());
    }
    
    @Test
    public void setCogomeTest(){
        rossi.setCognome("Bianchi");
        assertEquals("Bianchi", rossi.getCognome());
    }
    
    
    @Test
    public void equalsStessaEmailAltriDatiDiversiTest(){
        Docente emailUguale = new Docente("m.rossi@unisa.it", "Luca", "Bianchi");
        
        assertEquals(rossi, emailUguale);
        
    }
    
    @Test
    public void equalsCaseInsensitiveEmailTest(){
        Docente maiuscole = new Docente("M.ROSSI@UNISA.IT", "Mario", "Rossi");
        
        assertEquals(rossi, maiuscole);
        assertEquals(maiuscole, rossi);
        
    }
    
    @Test
    public void equalsEmailDiversaStessoNomeTest(){
        Docente omonimo = new Docente("m.rossi2@unisa.it", "Mario", "Rossi");
        
        assertNotEquals(rossi, omonimo);
        
    }
    
    @Test
    public void hashCodeCoerenteConEqualsConMaiuscoleTest(){
        Docente maiuscole = new Docente("M.rossi@unisa.it", "X", "Y");
        
        assertEquals(rossi.hashCode(), maiuscole.hashCode());
        
    }
    
    
    @Test
    public void compareToPerCognomeTest(){
        Docente bianchi = new Docente("l.bianchi@unisa.it", "Luigi", "Bianchi");
        
        assertTrue(bianchi.compareTo(rossi) < 0);
        assertTrue(rossi.compareTo(bianchi) > 0);
    }
    
    @Test
    public void compareToAParitaDiCognomePerNomeTest(){
        Docente Luca = new Docente("l.bianchi@unisa.it", "Luca", "Bianchi");
        
        assertTrue(Luca.compareTo(rossi) < 0);
    }
    
    @Test
    public void compareToAParitaDiCognomeENomePerEmailTest(){
        Docente omonimo = new Docente("z.rossi@unisa.it", "Mario", "Rossi");
        
        assertTrue(rossi.compareTo(omonimo) < 0);
    }
    
    @Test
    public void compareToCaseInsensitiveTest(){
        Docente bianchi = new Docente("x@unisa.it", "mario", "bianchi");
        Docente rossi = new Docente("y@unisa.it", "mario", "ROSSI");

        assertTrue(bianchi.compareTo(rossi) < 0);
        assertTrue(rossi.compareTo(bianchi) > 0);
    }
    
    @Test
    public void compareToCoerenteConEqualsTest(){
        Docente stessaEmail = new Docente("M.ROSSI@unisa.it", "luigi", "bianchi");

        assertEquals(0, rossi.compareTo(stessaEmail));
        assertEquals(0, rossi.compareTo(rossi));
    }
    
    @Test
    public void compareToConNullTest(){
        assertTrue(rossi.compareTo(null) < 0);
    }
    
    @Test
    public void ordinamentoDiUnaListaTest(){
        Docente bianchi = new Docente("a.bianchi@unisa.it", "Anna", "Bianchi");
        Docente rossiLuca = new Docente("l.rossii@unisa.it", "Luca", "Rossi");
        Docente rossiMario = new Docente("m.rossii@unisa.it", "Mario", "Rossi");
        
        List<Docente> lista = new ArrayList<>();
        lista.add(rossiMario);
        lista.add(rossi);
        lista.add(rossiLuca);
        lista.add(bianchi);
        Collections.sort(lista);
        
        assertSame(bianchi, lista.get(0));
        assertSame(rossiLuca, lista.get(1));
        assertSame(rossi, lista.get(2));
        assertSame(rossiMario, lista.get(3));
        
    }
    
    @Test
    public void TreeSetNonAmmetteEmailDuplicateTest(){
        Docente bianchi = new Docente("a.bianchi@unisa.it", "Anna", "Bianchi");
        Docente rossiLuca = new Docente("l.rossii@unisa.it", "Luca", "Rossi");
        Docente rossiMario = new Docente("m.rossii@unisa.it", "Mario", "Rossi");
        
        TreeSet<Docente> tree = new TreeSet<>();
        tree.add(rossi);
        tree.add(new Docente("M.ROSSI@unisa.it", "x", "y"));
        tree.add(new Docente("a.bianchi@unisa.it", "Anna", "Bianchi"));
 
        assertEquals(2, tree.size());
        assertEquals("Bianchi", tree.first().getCognome());
        
    }
    
    @Test 
    public void toStringContieneDatiTest(){
        String s = rossi.toString();
        assertTrue(s.contains("m.rossi@unisa.it"));
        assertTrue(s.contains("Mario"));
        assertTrue(s.contains("Rossi"));
    }
    
}
