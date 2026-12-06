package com.coopixel.www;

import java.util.Map;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;

import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

public class PongRespaldo extends GameApplication {

    private static final String JUGADOR_POSICION_Y = "jugadorPosicionY";
    private static final String JUGADOR_POSICION_X = "jugadorPosicionX";
    private Entity jugador;

    // public static void main(String[] args) {
    //     launch(args);
    // }

    @Override
    protected void initSettings(GameSettings gameSettings) {
        gameSettings.setWidth(352);
        gameSettings.setHeight(352);
        gameSettings.setTitle("Pong");
        gameSettings.setVersion("1.0.0");
    }

    @Override
    protected void initGame() {
        jugador = FXGL.entityBuilder()
                .at(100, 100)
                .viewWithBBox(new Rectangle(25, 25, Color.GREEN))
                .buildAndAttach();
    }

    @Override
    protected void initInput() {
        FXGL.onKey(KeyCode.D, () -> {
            jugador.translateX(5);
        });
        FXGL.onKey(KeyCode.A, () -> {
            jugador.translateX(-5);
        });
        FXGL.onKey(KeyCode.W, () -> {
            jugador.translateY(-5);
        });
        FXGL.onKey(KeyCode.S, () -> {
            jugador.translateY(5);
        });
    }

    @Override
    protected void initUI() {
        Text textoPosX = new Text();
        textoPosX.setTranslateX(10);
        textoPosX.setTranslateY(10);
        textoPosX.textProperty().bind(FXGL.getWorldProperties().stringProperty(JUGADOR_POSICION_X));
        Text textoPosY = new Text();
        textoPosY.setTranslateX(10);
        textoPosY.setTranslateY(20);
        textoPosY.textProperty().bind(FXGL.getWorldProperties().stringProperty(JUGADOR_POSICION_Y));
        FXGL.getGameScene().addUINodes(textoPosX, textoPosY);
    }

    @Override
    protected void initGameVars(Map<String, Object> vars) {
        vars.put(JUGADOR_POSICION_X, String.valueOf(""));
        vars.put(JUGADOR_POSICION_Y, String.valueOf(""));
    }

    @Override
    protected void onUpdate(double tpf) {
        FXGL.set(JUGADOR_POSICION_X, "X: " + jugador.getX());
        FXGL.set(JUGADOR_POSICION_Y, "Y: " + jugador.getY());
    }

}