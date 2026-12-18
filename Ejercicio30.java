import java.util.Scanner;

public class Ejercicio30 {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        System.out.println("Por favor, introduzca la primera hora.");
        System.out.print("Día: ");
        String dia1=entrada.next();
        System.out.print("Hora: ");
        Integer hora1=entrada.nextInt();
        System.out.println("Por favor, introduzca la segunda hora.");
        System.out.print("Día: ");
        String dia2=entrada.next();
        System.out.print("Hora: ");
        Integer hora2=entrada.nextInt();
        if(numerodia(dia1)==0 || numerodia(dia2)==0){
            System.out.println("Alguno de los días están mal. Vuelve a correr el programa");
        }
        else{
            Integer numerodia1=numerodia(dia1);
            Integer numerodia2=numerodia(dia2);
            Integer resultado=(((24-hora1)+(24*(numerodia2-numerodia1-1))+hora2));
            System.out.printf("Entre las %d :00 del %s y las %d :00 del %s hay %d hora/s \n",hora1,numerodia1,hora2,numerodia2,resultado);
        }
        
    }
    public static int numerodia(String dia){
        Integer numerodia=0;
        switch (dia){
            case "lunes":
                numerodia=1;
                break;
            case "martes":
                numerodia=2;
                break;
            case "miercoles":
                numerodia=3;
                break;
            case "jueves":
                numerodia=4;
                break;
            case "viernes":
                numerodia=5;
                break;
            case "sabado":
                numerodia=6;
                break;
            case "domingo":
                numerodia=7;
                break;
            default:
                numerodia=0;
        }
        return numerodia;
    }
}
