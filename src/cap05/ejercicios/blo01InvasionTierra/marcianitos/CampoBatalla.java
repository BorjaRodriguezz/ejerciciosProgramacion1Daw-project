package cap05.ejercicios.blo01InvasionTierra.marcianitos;

import practicasExamen.utils;

import java.util.Arrays;

public class CampoBatalla {
    private Humano humanos[];
    private Malvado malvados[];
    private String name;

    // Constructor
    public CampoBatalla(String name){
        this.name = name;
        this.humanos = new Humano[20];
        this.malvados = new Malvado[20];

        for (int i = 0; i < humanos.length; i++) {
            this.humanos[i] = new Humano("Humano-" + i);
            this.malvados[i] = new Malvado("Malvado-" + i);
        }

        Humano ultimoHumano = this.humanos[this.humanos.length - 1];
        ultimoHumano.setHp(ultimoHumano.getHp() * 2);
        Malvado ultimoMalvado = this.malvados[this.malvados.length - 1];
        ultimoMalvado.setHp(ultimoMalvado.getHp() * 2);
    }

    // Getter y Setter
    public void mezclahumanos () {
        for (int i = 0; i < humanos.length; i++) {
            int azar1 = utils.obtenerNumeroAzar(0, humanos.length - 1);
            int azar2 = utils.obtenerNumeroAzar(0, humanos.length - 1);
            
            // Intercambiamos el humano en la posición azar1 con el de azar2
            Humano temp = humanos[azar1];
            humanos[azar1] = humanos[azar2];
            humanos[azar2] = temp;
        }
    }

    public Humano[] getHumanos() {
        return humanos;
    }
    public void setHumanos(Humano humanos) {
        this.humanos = new Humano[]{humanos};
    }
    public Malvado[] getMalvados() {
        return malvados;
    }
    public void setMalvados(Malvado malvados) {
        this.malvados = new Malvado[]{malvados};
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // To String

    @Override
    public String toString() {
        return "CampoBatalla{" +
                "humanos=" + Arrays.toString(humanos) +
                ", malvados=" + Arrays.toString(malvados) +
                ", name='" + name + '\'' +
                '}';
    }

}
