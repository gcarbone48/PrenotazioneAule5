package it.unisa.diem.se.prenotazioneaule5.entities;

/**
 * @brief Rappresenta le tipologie di attività accademiche associabili a 
 * @class Prenotazione
 */
public enum TipoAttivita {
    /** Attività didattica di lezione frontale o esercitazione. */
    LEZIONE,
    /** Seminario, conferenza o evento scientifico. */
    SEMINARIO,
    /** Appello d'esame o prova di verifica. */
    ESAME,
    /** Seduta di laurea o proclamazione. */
    LAUREA,
    /** Altra tipologia di attività istituzionale non rientrante nelle precedenti. */
    ALTRO;
}
