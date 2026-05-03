/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab2p1_sebastiangalvez;
import java.util.Scanner;
/**
 *
 * @author Sebastián
 */
public class Lab2P1_SebastianGalvez {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int opcion;
        Scanner leer= new Scanner(System.in);
        System.out.println("Menu");
        System.out.println("Opcion 1: Dividir sin dividir");
        System.out.println("Opcion 2: Suma de digitos");
        System.out.println("Opcion 3: Es primo?");
        System.out.println("Opcion 4: Salir totalmente");
        opcion= leer.nextInt();
        while(opcion !=4){
            if(opcion ==1){ 
                char opc= 's';
                while (opc == 's' || opc == 'S'){
                System.out.println("Ingrese el dividendo: ");
                int dividendo= leer.nextInt();
                System.out.println("Ingrese el divisor: ");
                int divisor= leer.nextInt();
                int residuo=0;
                int resultado=0;  
                if(dividendo < divisor){
                        System.out.println("El divisor no puede ser mayor que el dividendo");
                }
                else
                    while(dividendo >= divisor){
                        dividendo= dividendo - divisor;
                        resultado= resultado + 1; 
                        residuo= dividendo;
                    }
                    System.out.println("El resultado es:"+resultado);
                    System.out.println("El residuo es:"+residuo);               
                    System.out.println("Desea continuar s/n?: ");
                    opc=leer.next().charAt(0);
                } 
                System.out.println("Menu");
                System.out.println("Opcion 1: Dividir sin dividir");
                System.out.println("Opcion 2: Suma de digitos");
                System.out.println("Opcion 3: Es primo?");
                System.out.println("Opcion 4: Salir totalmente");
                opcion= leer.nextInt();
           
            }
            else
                if(opcion == 2){
                    char opc= 's';
                    while (opc == 's' || opc == 'S'){
                    System.out.println("Ingrese el numero para sumar sus digitos: ");
                    int numero= leer.nextInt();
                    int suma= 0;
                    
                    if (numero <=0){
                        System.out.println("Solo puede ingresar numero mayores a 0");                        
                    }
                    else
                        while(numero > 0){
                        suma= suma + (numero  % 10);
                        numero= numero / 10;
                    }
                    System.out.println("La suma de los digitos es de: "+ suma);
                    System.out.println("Desea continuar s/n?: ");
                    opc=leer.next().charAt(0);
                    }
                    System.out.println("Menu");
                    System.out.println("Opcion 1: Dividir sin dividir");
                    System.out.println("Opcion 2: Suma de digitos");
                    System.out.println("Opcion 3: Es primo?");
                    System.out.println("Opcion 4: Salir totalmente");
                    opcion= leer.nextInt();
                }
                else
                    if(opcion ==3){
                        char opc= 's';
                        while (opc == 's' || opc == 'S'){
                            System.out.println("Ingrese un numero: ");
                            int numero= leer.nextInt();
                            int contador= 1;
                            int divisores= 0;
                            if(numero <=0){
                                System.out.println("El numero no puede ser 0");
                            }
                            else
                                while(contador <= numero){
                                    if (numero % contador ==0){
                                        divisores= divisores + 1;                                    
                                    }
                                    contador= contador + 1;                                   
                                }
                                if(divisores == 2){
                                    System.out.println("Es primo");
                                }
                                else{
                                    System.out.println("No es primo");
                                }
                                System.out.println("Desea continuar s/n?: ");
                                opc=leer.next().charAt(0);
                        }
                        System.out.println("Menu");
                        System.out.println("Opcion 1: Dividir sin dividir");
                        System.out.println("Opcion 2: Suma de digitos");
                        System.out.println("Opcion 3: Es primo?");
                        System.out.println("Opcion 4: Salir totalmente");
                        opcion= leer.nextInt();
                    }
            
        }//Fin del while 
        
    }//Fin del public static
    
}//Fin del public clas
