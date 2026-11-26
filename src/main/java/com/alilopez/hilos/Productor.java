package com.alilopez.hilos;

import com.alilopez.model.ColaImpresion;
import com.alilopez.model.Trabajo;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

/** Hilo productor: una PC que envía trabajos de impresión a la cola. */
public class Productor implements Runnable {
    private static final AtomicInteger SECUENCIA = new AtomicInteger();

    private final int idPc;
    private final ColaImpresion cola;

    public Productor(int idPc, ColaImpresion cola) {
        this.idPc = idPc;
        this.cola = cola;
    }

    public static void reiniciarSecuencia() { SECUENCIA.set(0); }

    @Override
    public void run() {
        String nombre = "PC " + idPc;
        var rnd = ThreadLocalRandom.current();
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(rnd.nextInt(800, 2500));          // el usuario "trabaja"
                Trabajo t = new Trabajo(SECUENCIA.incrementAndGet(), idPc, rnd.nextInt(1, 6));
                cola.producir(t, nombre);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();                 // fin ordenado
        }
    }
}
