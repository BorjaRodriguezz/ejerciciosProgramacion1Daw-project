package carpetaPersonal.tareasClase.capitulo01.operadores;

import java.util.Scanner;

public class CuotaHipoteca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitamos datos al usuario.

        System.out.println("Introzca el valor del Euribor: ");
        float euribor = sc.nextFloat();
        System.out.println("Introzca el valor del Diferencial: ");
        float diferencial = sc.nextFloat();
        System.out.println("Introzca el valor del Capital: ");
        float capital = sc.nextFloat();
        System.out.println("Introzca el número de plazos mensuales: ");
        int plazos = sc.nextInt();

        // Reaalizamos el cálculo.

        float intA = euribor + diferencial;
        float intM = ((intA / 12) / 100);

        double cuotaMensual = (capital * (intM * (Math.pow((1 + intM), plazos)) / (Math.pow(1 + intM, plazos)- 1)));

        // Resultado final

        System.out.println("Cuota mensual: " + cuotaMensual);
    }
}
