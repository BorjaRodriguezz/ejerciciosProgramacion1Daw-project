package examenes.EVA2.examen20260320.ejercicio04;

public class ClasesAnonimas {

    public class MultiploDe2 implements ComprobacionMatematica{

        @Override
        public boolean aplicar(int valor) {
            return false;
        }
    }

    public class MayorDe50 implements ComprobacionMatematica{
        @Override
        public boolean aplicar(int valor) {
            return false;
        }
    }

    public class esPrimo implements ComprobacionMatematica{
        @Override
        public boolean aplicar(int valor) {
            return false;
        }
    }
}
