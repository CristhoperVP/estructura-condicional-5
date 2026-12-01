package ejercicio.n2.trabajo.pkg5;

import java.util.Scanner;

public class EjercicioN2Trabajo5 {

    public static void main(String[] args) {
        
            Scanner entrada = new
        Scanner (System.in);
            
            System.out.println("ingrese un numero");
            int numero = entrada.nextInt();
            
            if (numero % 2 == 0) {
            System.out.println("el numero es par");
             }else{
            System.out.println("el numero es IMPAR");
            }


    }
    
}
