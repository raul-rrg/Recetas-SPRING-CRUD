package com.raul.recetas.javafx;

import javafx.scene.Node;
import javafx.scene.Group;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;

public class LucideIcon {

    public static Node trash(double size, Color color) {
        return wrap(size, new Group(
            path("M3 6h18", color),
            path("M19 6v14c0 1-1 2-2 2H7c-1 0-2-1-2-2V6", color),
            path("M8 6V4c0-1 1-2 2-2h4c1 0 2 1 2 2v2", color),
            path("M10 11v6", color),
            path("M14 11v6", color)
        ));
    }

    public static Node edit(double size, Color color) {
        return wrap(size, new Group(
            path("M12 3H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7", color),
            path("M18.375 2.625a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4Z", color)
        ));
    }

    public static Node scrollText(double size, Color color) {
        return wrap(size, new Group(
            path("M15 12h-5", color),
            path("M15 8h-5", color),
            path("M19 17V5a2 2 0 0 0-2-2H4", color),
            path("M8 21h12a2 2 0 0 0 2-2v-1a1 1 0 0 0-1-1H11a1 1 0 0 0-1 1v1a2 2 0 1 1-4 0V5a2 2 0 1 0-4 0v2a1 1 0 0 0 1 1h3", color)
        ));
    }

    public static Node notebookPen(double size, Color color) {
        return wrap(size, new Group(
            path("M13.4 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2v-7.4", color),
            path("M2 6h4", color),
            path("M2 10h4", color),
            path("M2 14h4", color),
            path("M2 18h4", color),
            path("M21.378 5.626a1 1 0 1 0-3.004-3.004l-5.01 5.012a2 2 0 0 0-.506.854l-.837 2.87a.5.5 0 0 0 .62.62l2.87-.837a2 2 0 0 0 .854-.506z", color)
        ));
    }

    public static Node save(double size, Color color) {
        return wrap(size, new Group(
            path("M15.2 3a2 2 0 0 1 1.4.6l3.8 3.8a2 2 0 0 1 .6 1.4V19a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2z", color),
            path("M17 21v-7a1 1 0 0 0-1-1H8a1 1 0 0 0-1 1v7", color),
            path("M7 3v4a1 1 0 0 0 1 1h7", color)
        ));
    }

    public static Node eraser(double size, Color color) {
        return wrap(size, new Group(
            path("m7 21-4.3-4.3c-1-1-1-2.5 0-3.4l9.6-9.6c1-1 2.5-1 3.4 0l5.6 5.6c1 1 1 2.5 0 3.4L13 21", color),
            path("M22 21H7", color),
            path("m5 11 9 9", color)
        ));
    }

    public static Node refreshCw(double size, Color color) {
        return wrap(size, new Group(
            path("M3 12a9 9 0 0 1 9-9 9.75 9.75 0 0 1 6.74 2.74L21 8", color),
            path("M21 3v5h-5", color),
            path("M21 12a9 9 0 0 1-9 9 9.75 9.75 0 0 1-6.74-2.74L3 16", color),
            path("M8 16H3v5", color)
        ));
    }

    public static Node x(double size, Color color) {
        return wrap(size, new Group(
            path("M18 6 6 18", color),
            path("M6 6l12 12", color)
        ));
    }

    private static SVGPath path(String datosSVG, Color color) {
        SVGPath trazo = new SVGPath();
        trazo.setContent(datosSVG);
        trazo.setFill(Color.TRANSPARENT);
        trazo.setStroke(color);
        trazo.setStrokeWidth(2);
        trazo.setStrokeLineCap(StrokeLineCap.ROUND);
        trazo.setStrokeLineJoin(StrokeLineJoin.ROUND);
        return trazo;
    }

    private static Node wrap(double tamanio, Group grupo) {
        // Los iconos Lucide están diseñados en un canvas de 24x24
        double escala = tamanio / 24.0;
        grupo.setScaleX(escala);
        grupo.setScaleY(escala);
        StackPane contenedor = new StackPane(grupo);
        contenedor.setPrefSize(tamanio, tamanio);
        contenedor.setMinSize(tamanio, tamanio);
        contenedor.setMaxSize(tamanio, tamanio);
        return contenedor;
    }
}
