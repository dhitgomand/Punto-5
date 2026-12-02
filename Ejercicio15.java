import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        Integer numbase=entrada.nextInt();
        Integer numexponente=entrada.nextInt();
        for (int i = 1; i <= numexponente; i++) {
         System.out.printf("%.0f ",Math.pow(numbase, i));   
        }
    }
}
