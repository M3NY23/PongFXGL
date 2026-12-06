package com.coopixel.www.fabrica;

import static com.almasb.fxgl.dsl.FXGL.entityBuilder;

import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.EntityFactory;
import com.almasb.fxgl.entity.SpawnData;
import com.almasb.fxgl.entity.Spawns;
import com.almasb.fxgl.entity.components.CollidableComponent;
import com.almasb.fxgl.physics.BoundingShape;
import com.almasb.fxgl.physics.HitBox;
import com.almasb.fxgl.physics.PhysicsComponent;
import com.almasb.fxgl.physics.box2d.dynamics.BodyType;
import com.almasb.fxgl.physics.box2d.dynamics.FixtureDef;
import com.coopixel.www.componentes.ComponentePaleta;
import com.coopixel.www.componentes.ComponentePaletaAdversario;
import com.coopixel.www.componentes.ComponentePelota;
import com.coopixel.www.enums.TipoEntidad;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class FabricaPong implements EntityFactory {

    @Spawns("pelota")
    public Entity nuevaPelota(SpawnData data) {
        PhysicsComponent fisicas = new PhysicsComponent();
        fisicas.setBodyType(BodyType.DYNAMIC);
        fisicas.setFixtureDef(new FixtureDef().density(0.3f).restitution(1.0f));
        fisicas.setOnPhysicsInitialized(() -> fisicas.setLinearVelocity(5 * 60, -5 * 60));
        
        return entityBuilder(data)
            .type(TipoEntidad.PELOTA)
            .view(new Circle(5,5,5, Color.WHITE))
            .bbox(new HitBox(BoundingShape.circle(5)))
            .with(fisicas)
            .with(new CollidableComponent(true))
            .with(new ComponentePelota())
            .build();
    }

    @Spawns("paleta")
    public Entity nuevaPaleta(SpawnData data) {
        boolean paletaJugador = data.get("JUGADOR");
        PhysicsComponent fisicas = new PhysicsComponent();
        fisicas.setBodyType(BodyType.KINEMATIC);

        return entityBuilder(data)
            .type(paletaJugador ? TipoEntidad.PALETA_JUAGADOR : TipoEntidad.PALETA_ADVERSARIO)
            .viewWithBBox(new Rectangle(20, 60, Color.WHITE))
            .with(new CollidableComponent(true))
            .with(fisicas)
            .with(paletaJugador ? new ComponentePaleta() : new ComponentePaletaAdversario())
            .build();
    }
}
