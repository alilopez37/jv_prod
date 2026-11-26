package com.alilopez.hilos;

import com.alilopez.model.ColaImpresion;
import com.alilopez.model.Trabajo;

/** Hilo consumidor: la impresora que toma trabajos de la cola y los imprime. */
public class Consumidor implements Runnable {
    private static final long MS_POR_PAGINA = 400;

    private final String nombre;
    private final ColaImpresion cola;

    public Consumidor(String nombre, ColaImpresion cola) {
        this.nombre = nombre;
        this.cola = cola;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Trabajo t = cola.consumir(nombre);
                Thread.sleep(t.paginas() * MS_POR_PAGINA);    // imprime
                cola.terminado(t, nombre);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
