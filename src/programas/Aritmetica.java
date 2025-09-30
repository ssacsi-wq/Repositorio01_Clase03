package programas;
import java.util.Scanner;
public class Aritmetica {
    public static void main (String[]args){
        double n1, n2, suma, promedio;
        Scanner lectura=new Scanner (System.in);
               
        System.out.print("Ingresar Numero 1:");
        n1=lectura.nextDouble();
        System.out.print("Ingresar Numero 2:");
        n2=lectura.nextDouble();
        
        suma=n1+n2;
        promedio=suma/2;
        
        System.out.println("La suma de los numeros es:"+suma);
        System.out.println("El promedio de los numeros es:"+promedio);  
    }
    
}



