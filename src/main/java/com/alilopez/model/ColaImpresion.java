package com.alilopez.model;

import com.alilopez.observer.Sujeto;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Buffer acotado del problema Productor-Consumidor.
 * <ul>
 *   <li>Exclusión mutua: {@link ReentrantLock} protege el acceso al buffer.</li>
 *   <li>Sincronización: {@link Semaphore} "vacios" (espacios libres) y "llenos" (trabajos pendientes).</li>
 * </ul>
 */
public class ColaImpresion extends Sujeto {
    private final int capacidad;
    private final Deque<Trabajo> buffer = new ArrayDeque<>();
    private final Lock mutex = new ReentrantLock(true);
    private final Semaphore vacios;
    private final Semaphore llenos = new Semaphore(0, true);

    public ColaImpresion(int capacidad) {
        this.capacidad = capacidad;
        this.vacios = new Semaphore(capacidad, true);
    }

    public int getCapacidad() { return capacidad; }

    /** Llamado por los productores (PCs). Bloquea si la cola está llena. */
    public void producir(Trabajo t, String origen) throws InterruptedException {
        if (!vacios.tryAcquire()) {
            notificar(new Evento(Evento.Tipo.PRODUCTOR_ESPERANDO, origen, t, snapshot()));
            vacios.acquire();                       // espera un espacio libre
        }
        List<Trabajo> estado;
        mutex.lock();                               // ---- sección crítica ----
        try {
            buffer.addLast(t);
            estado = List.copyOf(buffer);
        } finally {
            mutex.unlock();                         // ------------------------
        }
        llenos.release();                           // avisa: hay un trabajo más
        notificar(new Evento(Evento.Tipo.TRABAJO_ENCOLADO, origen, t, estado));
    }

    /** Llamado por el consumidor (impresora). Bloquea si la cola está vacía. */
    public Trabajo consumir(String origen) throws InterruptedException {
        if (!llenos.tryAcquire()) {
            notificar(new Evento(Evento.Tipo.CONSUMIDOR_ESPERANDO, origen, null, snapshot()));
            llenos.acquire();                       // espera un trabajo
        }
        Trabajo t;
        List<Trabajo> estado;
        mutex.lock();                               // ---- sección crítica ----
        try {
            t = buffer.removeFirst();
            estado = List.copyOf(buffer);
        } finally {
            mutex.unlock();                         // ------------------------
        }
        vacios.release();                           // avisa: hay un espacio libre
        notificar(new Evento(Evento.Tipo.IMPRIMIENDO, origen, t, estado));
        return t;
    }

    /** Notifica que la impresora terminó un trabajo. */
    public void terminado(Trabajo t, String origen) {
        notificar(new Evento(Evento.Tipo.TRABAJO_IMPRESO, origen, t, snapshot()));
    }

    private List<Trabajo> snapshot() {
        mutex.lock();
        try {
            return List.copyOf(buffer);
        } finally {
            mutex.unlock();
        }
    }
}
