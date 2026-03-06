import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Definir arreglos de 7 números
        double[] arreglo1 = new double[7];
        double[] arreglo2 = new double[7];
        double[] arreglo3 = new double[7];
        double sumaTotal = 0;

        System.out.println("--- Registro de 7 números ---");

        // 2. Llenar arreglos y calcular diferencia
        for (int i = 0; i < 7; i++) {
            System.out.print("Arreglo 1 [" + i + "]: ");
            arreglo1[i] = sc.nextDouble();
            System.out.print("Arreglo 2 [" + i + "]: ");
            arreglo2[i] = sc.nextDouble();

            // Llenar el tercero con la resta
            arreglo3[i] = arreglo1[i] - arreglo2[i];
            sumaTotal += arreglo3[i];
        }

        // 3. Mostrar datos del tercer arreglo
        System.out.println("\n--- Datos del Tercer Arreglo (Diferencia) ---");
        for (double num : arreglo3) {
            System.out.println("[" + num + "]");
        }

        // 4. Mostrar el promedio
        System.out.println("\nPromedio del tercer arreglo: " + (sumaTotal / 7));

        sc.close();
    }
}