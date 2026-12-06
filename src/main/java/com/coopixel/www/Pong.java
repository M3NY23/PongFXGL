package com.coopixel.www;

import static com.almasb.fxgl.dsl.FXGL.entityBuilder;
import static com.almasb.fxgl.dsl.FXGL.getAppHeight;
import static com.almasb.fxgl.dsl.FXGL.getAppWidth;
import static com.almasb.fxgl.dsl.FXGL.getDialogService;
import static com.almasb.fxgl.dsl.FXGL.getGameController;
import static com.almasb.fxgl.dsl.FXGL.getGameScene;
import static com.almasb.fxgl.dsl.FXGL.getGameWorld;
import static com.almasb.fxgl.dsl.FXGL.getInput;
import static com.almasb.fxgl.dsl.FXGL.getPhysicsWorld;
import static com.almasb.fxgl.dsl.FXGL.getWorldProperties;
import static com.almasb.fxgl.dsl.FXGL.inc;
import static com.almasb.fxgl.dsl.FXGL.spawn;

import java.util.Map;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.SpawnData;
import com.almasb.fxgl.input.UserAction;
import com.almasb.fxgl.physics.CollisionHandler;
import com.almasb.fxgl.physics.HitBox;
import com.coopixel.www.componentes.ComponentePaleta;
import com.coopixel.www.enums.TipoEntidad;
import com.coopixel.www.fabrica.FabricaPong;

import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class Pong extends GameApplication {

    private static final String PUNTAJE_ADVERSARIO = "PUNTAJE_ADVERSARIO";
    private static final String PUNTAJE_JUGADOR = "PUNTAJE_JUGADOR";
    private ComponentePaleta jugador;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    protected void initSettings(GameSettings gameSettings) {
        // gameSettings.setWidth(600);
        // gameSettings.setHeight(400);
        gameSettings.setTitle("Pong");
        gameSettings.setVersion("1.0.0");
    }

    @Override
    protected void initGame() {
        getWorldProperties().<Integer>addListener(PUNTAJE_JUGADOR, (anterior, nuevo) -> {
            if (nuevo == 11) {
                muestraDialogoGanador("Jugador");
            }
        });

        getWorldProperties().<Integer>addListener(PUNTAJE_ADVERSARIO, (anterior, nuevo) -> {
            if (nuevo == 11) {
                muestraDialogoGanador("Maquina");
            }
        });

        getGameWorld().addEntityFactory(new FabricaPong());
        getGameScene().setBackgroundColor(Color.BLACK);
        inicializaParedes();
        inicializaObjetos();
    }

    private void inicializaObjetos() {
        Entity pelota = spawn("pelota", getAppWidth() / 2 - 5, getAppHeight() / 2 - 5);
        Entity paletaJugador = spawn("paleta",
                new SpawnData(getAppWidth() / 4, getAppHeight() / 2 - 30).put("JUGADOR", true));
        Entity paletaAdversario = spawn("paleta",
                new SpawnData(3 * getAppWidth() / 4, getAppHeight() / 2 - 30).put("JUGADOR", false));

        jugador = paletaJugador.getComponent(ComponentePaleta.class);
    }

    private void inicializaParedes() {
        Entity paredes = entityBuilder().type(TipoEntidad.PARED).collidable().buildScreenBounds(150);
        getGameWorld().addEntity(paredes);
    }

    private void muestraDialogoGanador(String ganador) {
        getDialogService().showMessageBox(("¡GANA " + ganador + "!").toUpperCase(), getGameController()::exit);
    }

    @Override
    protected void initInput() {
        getInput().addAction(new UserAction("Arriba") {
            @Override
            protected void onAction() {
                jugador.arriba();
            }

            @Override
            protected void onActionEnd() {
                jugador.parar();
            }
        }, KeyCode.UP);

        getInput().addAction(new UserAction("Abajo") {
            @Override
            protected void onAction() {
                jugador.abajo();
            }

            @Override
            protected void onActionEnd() {
                jugador.parar();
            }
        }, KeyCode.DOWN);
    }

    @Override
    protected void initGameVars(Map<String, Object> vars) {
        vars.put(PUNTAJE_JUGADOR, 0);
        vars.put(PUNTAJE_ADVERSARIO, 0);
    }

    @Override
    protected void initPhysics() {
        getPhysicsWorld().setGravity(0, 0);
        getPhysicsWorld().addCollisionHandler(new CollisionHandler(TipoEntidad.PELOTA, TipoEntidad.PARED) {
            @Override
            protected void onHitBoxTrigger(Entity a, Entity b, HitBox boxA, HitBox boxB) {
                if (boxB.getName().equals("LEFT")) {
                    inc(PUNTAJE_ADVERSARIO, +1);
                } else if (boxB.getName().equals("RIGHT")) {
                    inc(PUNTAJE_JUGADOR, +1);
                }
            }
        });
    }

    @Override
    protected void initUI() {
        Text etiquetaPuntajeJugador = new Text();
        Text etiquetaPuntajeAdversario = new Text();

        etiquetaPuntajeJugador.setTranslateX(20);
        etiquetaPuntajeJugador.setTranslateY(20);

        etiquetaPuntajeAdversario.setTranslateX(getAppWidth() - 20);
        etiquetaPuntajeAdversario.setTranslateY(20);

        etiquetaPuntajeJugador.textProperty()
                .bind(FXGL.getWorldProperties().intProperty(PUNTAJE_JUGADOR).asString());
        etiquetaPuntajeAdversario.textProperty()
                .bind(FXGL.getWorldProperties().intProperty(PUNTAJE_ADVERSARIO).asString());

        etiquetaPuntajeJugador.setFill(Color.WHITE);
        etiquetaPuntajeAdversario.setFill(Color.WHITE);

        FXGL.getGameScene().addUINodes(etiquetaPuntajeJugador, etiquetaPuntajeAdversario);
    }

}