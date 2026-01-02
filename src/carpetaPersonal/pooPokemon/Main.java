package carpetaPersonal.pooPokemon;

public class Main {
    public static void main(String[] args) {
        Pokemon pokemon1 = new Pokemon("Pikachu", "Eléctrico");
        Pokemon pokemon2 = new Pokemon("Charmander", "Fuego");

        // Batalla
        System.out.println("¡COMIENZA LA BATALLA!");
        System.out.println("---------------------");

        // Bucle de la batalla
        while (pokemon1.hp > 0 && pokemon2.hp > 0) {
            pokemon1.atacar("impactrueno", pokemon2);

            if (pokemon2.hp <= 0){
                System.out.println(pokemon2.name + " se ha debilitado.");
                System.out.println("¡" + pokemon1.name + " ha ganado!");
                break;
            }

            pokemon2.atacar("ascuas", pokemon1);

            if (pokemon1.hp <= 0){
                System.out.println(pokemon1.name + " se ha debilitado.");
                System.out.println("¡" + pokemon2.name + " ha ganado!");
                break;
            }

            System.out.println("---------------------");
        }

        System.out.println("---------------------");
        System.out.println("La batalla ha terminado.");
    }
}
