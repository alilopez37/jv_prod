package com.alilopez.simulacion;

import com.alilopez.hilos.Consumidor;
import com.alilopez.hilos.Productor;
import com.alilopez.model.ColaImpresion;
import com.alilopez.observer.Observador;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Arranca y detiene los hilos virtuales (productores y consumidor) sobre una cola compartida. */
public class Simulador {
    public static final int NUM_PCS = 3;
    public static final int CAPACIDAD_COLA = 5;

    private final List<Observador> observadores = new CopyOnWriteArrayList<>();
    private final List<Thread> hilos = new ArrayList<>();
    private ColaImpresion cola;

    public void agregarObservador(Observador o)  { observadores.add(o); if (cola != null) cola.agregarObservador(o); }
    public void eliminarObservador(Observador o) { observadores.remove(o); if (cola != null) cola.eliminarObservador(o); }

    public boolean enEjecucion() { return !hilos.isEmpty(); }

    public void iniciar() {
        if (enEjecucion()) return;
        // Cola nueva en cada ejecución: semáforos y buffer quedan en estado inicial.
        cola = new ColaImpresion(CAPACIDAD_COLA);
        observadores.forEach(cola::agregarObservador);
        Productor.reiniciarSecuencia();

        hilos.add(Thread.ofVirtual().name("impresora").start(new Consumidor("Impresora", cola)));
        for (int i = 1; i <= NUM_PCS; i++) {
            hilos.add(Thread.ofVirtual().name("pc-" + i).start(new Productor(i, cola)));
        }
    }

    public void detener() {
        if (cola != null) observadores.forEach(cola::eliminarObservador); // ignora eventos tardíos
        hilos.forEach(Thread::interrupt);
        hilos.clear();
    }
}
