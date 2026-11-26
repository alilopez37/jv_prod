package com.alilopez.observer;

import com.alilopez.model.Evento;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Sujeto observable. La lista es thread-safe porque notifican varios hilos virtuales. */
public abstract class Sujeto {
    private final List<Observador> observadores = new CopyOnWriteArrayList<>();

    public void agregarObservador(Observador o)  { observadores.add(o); }
    public void eliminarObservador(Observador o) { observadores.remove(o); }

    protected void notificar(Evento evento) {
        for (Observador o : observadores) o.actualizar(evento);
    }
}
