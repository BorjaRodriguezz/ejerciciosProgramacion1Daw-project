package cap05.ejercicios.blo01InvasionTierra.marcianitos;

import practicasExamen.utils;

public class Humano {
    private int hp;
    private String name;
    private boolean vivo;

    public Humano(String name) {
        this.hp = utils.obtenerNumeroAzar(50, 100);
        this.vivo = true;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    @Override
    public String toString() {
        return name + "-" + hp + "-" + vivo;
    }
}
