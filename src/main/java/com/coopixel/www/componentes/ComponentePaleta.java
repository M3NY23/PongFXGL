package com.coopixel.www.componentes;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.component.Component;
import com.almasb.fxgl.physics.PhysicsComponent;

public class ComponentePaleta extends Component {
    public static final double VELOCIDAD_PALETA = 420;

    protected PhysicsComponent fisicas;

    public void arriba() {
        if(entity.getY() >= VELOCIDAD_PALETA / 60) {
            fisicas.setVelocityY(-VELOCIDAD_PALETA);
            return;
        }
        parar();
    }

    public void abajo() {
        if(entity.getBottomY() <= FXGL.getAppHeight() - (VELOCIDAD_PALETA / 60)) {
            fisicas.setVelocityY(VELOCIDAD_PALETA);
            return;
        }
        parar();
    }

    public void parar() {
        fisicas.setLinearVelocity(0, 0);
    }
}
