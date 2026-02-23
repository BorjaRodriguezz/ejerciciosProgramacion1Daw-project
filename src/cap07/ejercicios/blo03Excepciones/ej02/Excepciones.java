package cap07.ejercicios.blo03Excepciones.ej02;

class FraseVaciaException extends Exception {
    public FraseVaciaException(String mensaje) { super(mensaje); }
}

class FraseCortaException extends Exception {
    public FraseCortaException(String mensaje) { super(mensaje); }
}

class FaltaBombillaException extends Exception {
    public FaltaBombillaException(String mensaje) { super(mensaje); }
}

class PalabraOfensivaException extends Exception {
    public PalabraOfensivaException(String mensaje) { super(mensaje); }
}
