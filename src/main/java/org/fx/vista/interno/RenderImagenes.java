package org.fx.vista.interno;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class RenderImagenes { // revisar cuantos son los px que hay que correr xq me da cualquier cosa
    private final Image frames;
    private int tamañoCelda;
    public RenderImagenes(int tamañoCelda) {
        this.frames = new Image(getClass().getResource("/robots_con_diamante.png").toExternalForm());
        this.tamañoCelda = tamañoCelda;
    }

    private ImageView setView(int ancho){
        ImageView view = new ImageView(frames);
        view.setViewport(new Rectangle2D(ancho * 32, 0, 32, 32));
        view.setFitWidth(tamañoCelda);
        view.setFitHeight(tamañoCelda);
        return view;
    }

    public ImageView getJugadorFrames() {
        return setView(0);
    }

    public ImageView getRobotLentoFrames() {
        return setView(6);
    }

    public ImageView getRobotRapidoFrames() {
        return setView(10);
    }

    public ImageView getDiamanteFrames() {
        return setView(14);
    }

    public ImageView getIncendiadaFrames() {
        return setView(13);
    }

}
