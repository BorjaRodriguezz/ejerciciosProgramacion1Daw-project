package cap05.ejercicios.blo04InstanciasVsStatic.ej02;

public class Banco {
    // Esta tasa es la misma para TODOS. Si la cambio, afecta a todos.
    public static double tasaDeInteres = 0.05; // 5% por defecto

    public static void cambiarTasaDeInteres(double nuevaTasa) {
        tasaDeInteres = nuevaTasa;
    }
}
