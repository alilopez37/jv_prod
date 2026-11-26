package com.alilopez.pantallas;

import com.alilopez.Main;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

import static com.almasb.fxgl.dsl.FXGL.*;

public class PantallaInicio implements Pantalla {

    @Override
    public void mostrar() {
        getGameScene().setBackgroundColor(Color.web("#1e2a38"));

        Text titulo = getUIFactoryService().newText("Simulador de Cola de Impresión", Color.WHITE, 36);
        Text subtitulo = getUIFactoryService().newText(
                "Algoritmo Productor - Consumidor", Color.LIGHTGRAY, 20);

        HBox ilustracion = crearIlustracion();

        Button btnIniciar = getUIFactoryService().newButton("Iniciar simulación");
        btnIniciar.setOnAction(e -> Main.GESTOR.cambiarA("simulacion"));

        Button btnSalir = getUIFactoryService().newButton("Salir");
        btnSalir.setOnAction(e -> getGameController().exit());

        Node btnConfig;
        VBox botones = new VBox(12, btnIniciar, btnSalir);
        botones.setAlignment(Pos.CENTER);

        VBox contenido = new VBox(30, titulo, subtitulo, ilustracion, botones);
        contenido.setAlignment(Pos.CENTER);
        contenido.setPrefSize(getAppWidth(), getAppHeight());

        addUINode(contenido);
    }

    /** Computadoras -> cola de 5 casillas -> impresora */
    private HBox crearIlustracion() {
        VBox pcs = new VBox(8,
                bloque("PC 1", 70, 40, Color.STEELBLUE),
                bloque("PC 2", 70, 40, Color.STEELBLUE),
                bloque("PC 3", 70, 40, Color.STEELBLUE));
        pcs.setAlignment(Pos.CENTER);

        HBox cola = new HBox(6);
        for (int i = 0; i < 5; i++) {
            Color c = i < 2 ? Color.WHITE : Color.web("#3c4a5c"); // 2 trabajos de ejemplo
            cola.getChildren().add(bloque("", 40, 50, c));
        }
        cola.setAlignment(Pos.CENTER);

        StackPane impresora = bloque("Impresora", 100, 70, Color.DARKORANGE);

        HBox fila = new HBox(40, pcs, flecha(), cola, flecha(), impresora);
        fila.setAlignment(Pos.CENTER);
        return fila;
    }

    private StackPane bloque(String texto, double w, double h, Color color) {
        Rectangle r = new Rectangle(w, h, color);
        r.setArcWidth(10);
        r.setArcHeight(10);
        Text t = getUIFactoryService().newText(texto, Color.BLACK, 12);
        return new StackPane(r, t);
    }

    private Text flecha() {
        return getUIFactoryService().newText("→", Color.WHITE, 30);
    }
}
