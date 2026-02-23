package cap07.ejercicios.blo03Excepciones.ej02;

public class ValidadorFrase {

    // La función avisa de todas las excepciones que podría llegar a lanzar
    public static void analizarFrase(String frase) throws FraseVaciaException, FraseCortaException, FaltaBombillaException, PalabraOfensivaException {

        // 1. Quitar espacios al principio y final. Si queda vacía, salta la excepción.
        if (frase.trim().isEmpty()) {
            throw new FraseVaciaException("La frase está vacía o solo contiene espacios.");
        }

        // 2. Comprobar palabras ofensivas (lo pasamos a minúsculas para comparar bien)
        String fraseMinusculas = frase.toLowerCase();
        if (fraseMinusculas.contains("tonto") || fraseMinusculas.contains("tonta") || fraseMinusculas.contains("idiota")) {
            throw new PalabraOfensivaException("La frase contiene vocabulario no permitido.");
        }

        // 3. Contar las palabras. Separamos la frase por los espacios en blanco
        String[] palabras = frase.trim().split("\\s+");
        if (palabras.length < 3) {
            throw new FraseCortaException("La frase es muy corta. Debe tener al menos 3 palabras.");
        }

        // 4. Comprobar si contiene "bombilla"
        if (!fraseMinusculas.contains("bombilla")) {
            throw new FaltaBombillaException("A la frase le falta la palabra mágica: 'bombilla'.");
        }

        // Si sobrevive a todos los "if", la frase es válida
        System.out.println("¡Frase validada con éxito! Has iluminado el programa.");
    }
}
