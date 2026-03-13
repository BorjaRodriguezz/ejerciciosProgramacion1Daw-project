package examenes.EVA2.examen20260313.ej04_ComprobacionEdad;

import java.util.Date;

public interface ComprobarEdad {

    public void onComprobarEdad(Date fechaNacimiento) throws EdadInvalidaException;
}
