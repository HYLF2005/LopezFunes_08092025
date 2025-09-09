/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lopezfunes_08092025;

/**
 *
 * @author UFG
 */
import java.util.Scanner;
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //tamaño del arreglo
        int cantidad_elementos = 5;
        //creacion de la intancia de arreglos de numeros 
        int[] numeros_desordenados = new int[cantidad_elementos];
        int[] numeros_ordenados = new int[cantidad_elementos];
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("por favor ingrese "+cantidad_elementos+" numeros enteros de manera desordenada");
        
        for(int i = 0; i<numeros_desordenados.length; i++){
            //se solicita el ingreso de un valor 
            System.out.print("Digite el elemento "+(i+1));
            //se digita el valor desde el teclado
            numeros_desordenados[i] = scanner.nextInt();
        }
        
        System.out.println("Usted digito los siguientes numeros:");
        
        for(int j = 0; j < numeros_desordenados.length; j++){
            System.out.print(numeros_desordenados[j]+" ");
        }
        
        System.out.println();
        
        numeros_ordenados = ordenar(numeros_desordenados);
        
        System.out.println("Los numeros ordenados son: ");
        for(int k=0; k < numeros_ordenados.length; k++){
            System.out.print(numeros_ordenados[k]+" ");
        }
        System.out.println();
        
    }
    //funcion para ordenar un arreglo uni dimensional 
    public static int[] ordenar( int[] arreglo ){
        //se recorre el arreglo para evaluar cada posicion 
        for(int i=0; i<arreglo.length - 1; i++){
            
            //se hace el recorrido para comparar las posiciones
            for(int j=0; j<arreglo.length - 1; j++){
                
                //se evalua el valor de cada elemento
                
                if (arreglo[j] > arreglo[j+1]){
                    int mayor = arreglo[j];
                    arreglo[j] = arreglo[j+1];
                    arreglo[j+1] = mayor;
                }
            }
            
        }
        return arreglo;
        
    }
}
