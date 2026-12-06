package com.coopixel.www.componentes;

import com.almasb.fxgl.entity.component.Component;
import com.almasb.fxgl.physics.PhysicsComponent;

import javafx.geometry.Point2D;

import static com.almasb.fxgl.dsl.FXGL.*;
import static java.lang.Math.*;

public class ComponentePelota extends Component {
    private PhysicsComponent fisicas;

    @Override
    public void onUpdate(double tpf) {
        controlarVelocidad();
        verificarSalidaPantalla();
    }

    private void verificarSalidaPantalla() {
        var viewport = getGameScene().getViewport();
        var areaVisible = viewport.getVisibleArea();

        if (getEntity().getBoundingBoxComponent().isOutside(areaVisible)) {
            fisicas.overwritePosition(new Point2D(getAppWidth() / 2, getAppHeight() / 2));
        }
    }

    private void controlarVelocidad() {

        // Controlar velocidad en el eje X
        if (abs(fisicas.getVelocityX()) < 5 * 60) {
            fisicas.setVelocityX(signum(fisicas.getVelocityX()) * 5 * 60);
        }

        // Controlar velocidad en el eje Y
        if (abs(fisicas.getVelocityY()) > 5 * 60 * 2) {
            fisicas.setVelocityY(signum(fisicas.getVelocityY()) * 5 * 60);
        }
    }
}
