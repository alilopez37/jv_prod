package com.alilopez.model;

import java.util.List;

/**
 * Evento publicado por la cola hacia los observadores.
 * @param tipo    qué ocurrió
 * @param origen  nombre del hilo que lo provocó (PC n / Impresora)
 * @param trabajo trabajo involucrado (puede ser null en esperas)
 * @param cola    copia inmutable del contenido de la cola en ese instante
 */
public record Evento(Tipo tipo, String origen, Trabajo trabajo, List<Trabajo> cola) {

    public enum Tipo {
        PRODUCTOR_ESPERANDO,   // cola llena: la PC se bloquea en el semáforo "vacios"
        TRABAJO_ENCOLADO,      // la PC agregó un trabajo
        CONSUMIDOR_ESPERANDO,  // cola vacía: la impresora se bloquea en el semáforo "llenos"
        IMPRIMIENDO,           // la impresora tomó un trabajo
        TRABAJO_IMPRESO        // la impresora terminó un trabajo
    }
}
