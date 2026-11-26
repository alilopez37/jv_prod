package com.alilopez.observer;

import com.alilopez.model.Evento;

/** Observador del patrón Observer: recibe los eventos que publica un {@link Sujeto}. */
public interface Observador {
    void actualizar(Evento evento);
}
