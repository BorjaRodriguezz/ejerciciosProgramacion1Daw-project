package carpetaPersonal.pooPokemon;

import jdk.jshell.execution.Util;
import practicasExamen.utils;

public class Pokemon {
//     Definimos como es un pokemon.

    // Atributos (Las características)
    String name; // Ej: Pikachu
    String tipo; // Ej: Eléctrico
    int hp; // Ej: 100;

    // Constructor
    public Pokemon(String name,String tipo) {
        this.name = name;
        this.tipo = tipo;
        this.hp = 100;
    }

//     Metodo para atacar.
    public void atacar(String nameAtk, Pokemon enemigo) {
        System.out.println(this.name + " usó " + nameAtk + ".");
        enemigo.recibirDano(5 * utils.obtenerNumeroAzar(1, 5));
    }

    // Metodo para recibir daño.
    public void recibirDano(int cantidad) {
        this.hp -= cantidad;

        // POr si la vida llega a 0.
        if (this.hp <= 0) {
            this.hp = 0;
        }

        System.out.println(this.name + " ha recibido " + cantidad + " de daño.");
    }

    // ToString
    @Override
    public String toString() {
        return "name='" + name + '\'' +
                ", tipo='" + tipo + '\'' +
                ", hp=" + hp;
    }
}
