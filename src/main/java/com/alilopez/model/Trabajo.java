package com.alilopez.model;

/** Trabajo de impresión generado por una PC. */
public record Trabajo(int id, int pc, int paginas) {
    @Override
    public String toString() {
        return "#" + id + " (PC " + pc + ", " + paginas + " pág)";
    }
}
