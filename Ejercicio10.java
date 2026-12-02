import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        Integer i=0;
        Integer total=0;
        Integer numero=entrada.nextInt();
        while(numero>=0){
            total=total+numero;
            i=i+1;
            numero=entrada.nextInt();
       }
       System.out.printf("La media es %.2f \n",(float)((float)total/i));               
    }
}
