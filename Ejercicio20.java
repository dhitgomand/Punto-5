import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Introduce la altura de la pirámide: ");
        int altura = entrada.nextInt();
        String caracter=entrada.next();
        for (int fila = 1; fila <= altura; fila++) {
            for (int espacio = 0; espacio < altura - fila; espacio++) {
                System.out.print(" ");
            }
            for (int columna = 0; columna < 2 * fila - 1; columna++) {
                if (fila == 1 || fila == altura || columna == 0 || columna == 2 * fila - 2) {
                    System.out.print(caracter);
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        } 
    }
}
