import java.util.Scanner;

public class Ejercicio25 {
    public static void main(String[] args) {
        System.out.println("Introduce el número por teclado");
        Scanner entrada=new Scanner(System.in);
        String numero=entrada.next();
        String numeroreves="";
        for (int i = numero.length()-1; i >= 0; i--) {
            numeroreves=numeroreves+numero.charAt(i);        
        }
        System.out.println(numeroreves);
    }
}
