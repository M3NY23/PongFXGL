package com.coopixel.www.componentes;

import com.almasb.fxgl.entity.Entity;
import com.coopixel.www.enums.TipoEntidad;

public class ComponentePaletaAdversario extends ComponentePaleta {
    private Entity pelota;

    @Override
    public void onUpdate(double tpf) {
        if (pelota == null) {
            pelota = entity.getWorld().getSingletonOptional(TipoEntidad.PELOTA).orElse(null);
            return;
        }
        ejecutarMovimientoInteligente();
    }

    private void ejecutarMovimientoInteligente() {
        Entity paleta = entity;

        boolean pelotaIzquierda = pelota.getRightX() <= paleta.getX();

        if (pelota.getY() < paleta.getY()) {
            if (pelotaIzquierda) {
                arriba();
            } else {
                abajo();
            }
        } else if (pelota.getY() > paleta.getY()) {
            if (pelotaIzquierda) {
                abajo();
            } else {
                arriba();
            }
        } else {
            parar();
        }
    }    
}
