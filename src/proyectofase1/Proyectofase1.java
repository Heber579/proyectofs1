/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofase1;



import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


/**
 *
 * @author juanh
 */
public class Proyectofase1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector = new Scanner(System.in);
        String pregunta;
        int opc;
        do{
        System.out.println("Ingrese el tipo de conjunto que desea realizar");
        System.out.println("1. Unión (A ∪ B)");
        System.out.println("2. Intersección (A ∩ B)");
        System.out.println("3. Diferencia (A − B)");
        System.out.println("4. Diferencia (B − A)");
        System.out.println("5. Diferencia Simétrica (A △ B)");
        System.out.print("Opción: ");
        opc=lector.nextInt();
        switch (opc){
            case 1:{
                union ();
                break;
            }
            case 2: {
                interseccion ();
                break;
            }
            case 3:{
                difA ();
                break;
            }
            case 4:{
                difB ();
                break;
            }
            case 5:{
                difsimet ();
                break;
            }
        }
            System.out.println("Desea hacer otra operacion?");
            pregunta=lector.next();
        }while (pregunta.equals("si"));
    }
 public static void union (){
     String conjA, conjB, pregunta;
     Scanner lector=new Scanner (System.in);
     do{
     System.out.println("Ingrese los valores del conjunto 'A'");
     System.out.println("Separados por comas (Ejemplo: 1, 2, 3)");
     conjA=lector.next();
     System.out.println("Ingrese los valores del conjunto 'B'");
     System.out.println("Separados por comas (Ejemplo: 4, 5, 6)");
     conjB=lector.next();
     Set<String> conjuntoA = new HashSet<>(Arrays.asList(conjA.replace(" ", "").split(",")));
     Set<String> conjuntoB = new HashSet<>(Arrays.asList(conjB.replace(" ", "").split(",")));
     conjuntoA.addAll(conjuntoB); 
     System.out.println("Unión A ∪ B: " + conjuntoA);
     guardarArchivo(conjA, conjB, conjuntoA.toString());
     System.out.println("Desea realizar otra union?");
        pregunta=lector.next();
        }while (pregunta.equals("si"));
    } 
 public static void interseccion (){
     String conjA, conjB, pregunta;
     Scanner lector=new Scanner (System.in);
     do{
     System.out.println("Ingrese los valores del conjunto 'A'");
     System.out.println("Separados por comas (Ejemplo: 1, 2, 3)");
     conjA=lector.next();
     System.out.println("Ingrese los valores del conjunto 'B'");
     System.out.println("Separados por comas (Ejemplo: 4, 5, 6)");
     conjB=lector.next();
     Set<String> conjuntoA = new HashSet<>(Arrays.asList(conjA.replace(" ", "").split(",")));
     Set<String> conjuntoB = new HashSet<>(Arrays.asList(conjB.replace(" ", "").split(",")));
     conjuntoA.retainAll(conjuntoB);
//retainAll() mantiene solo los elementos que están en ambos conjuntos.
//Es decir, elimina de conjuntoA todo lo que no esté también en conjuntoB.    
     System.out.println("Intersección A ∩ B: " + conjuntoA);
     guardarArchivo(conjA, conjB, conjuntoA.toString());
     System.out.println("Desea realizar otra interseccion?");
        pregunta=lector.next();
        }while (pregunta.equals("si"));     
    }
 public static void difA (){
     String conjA, conjB, pregunta;
     Scanner lector=new Scanner (System.in);
     do{
     System.out.println("Ingrese los valores del conjunto 'A'");
     System.out.println("Separados por comas (Ejemplo: 1, 2, 3)");
     conjA=lector.next();
     System.out.println("Ingrese los valores del conjunto 'B'");
     System.out.println("Separados por comas (Ejemplo: 4, 5, 6)");
     conjB=lector.next();
     Set<String> conjuntoA = new HashSet<>(Arrays.asList(conjA.replace(" ", "").split(",")));
     Set<String> conjuntoB = new HashSet<>(Arrays.asList(conjB.replace(" ", "").split(",")));
     conjuntoA.removeAll(conjuntoB); // diferencia de A y B
     System.out.println("Diferencia A - B: " + conjuntoA);
     guardarArchivo(conjA, conjB, conjuntoA.toString());
     System.out.println("Desea realizar otra diferencia A - B?");
        pregunta=lector.next();
        }while (pregunta.equals("si"));
    }
 public static void difB (){
     String conjA, conjB, pregunta;
     Scanner lector=new Scanner (System.in);
     do{
     System.out.println("Ingrese los valores del conjunto 'A'");
     System.out.println("Separados por comas (Ejemplo: 1, 2, 3)");
     conjA=lector.next();
     System.out.println("Ingrese los valores del conjunto 'B'");
     System.out.println("Separados por comas (Ejemplo: 4, 5, 6)");
     conjB=lector.next();
     Set<String> conjuntoA = new HashSet<>(Arrays.asList(conjA.replace(" ", "").split(",")));
     Set<String> conjuntoB = new HashSet<>(Arrays.asList(conjB.replace(" ", "").split(",")));
     conjuntoB.removeAll(conjuntoA); // diferencia de B y A
     System.out.println("Diferencia B - A: " + conjuntoB);
     guardarArchivo(conjA, conjB, conjuntoB.toString());
     System.out.println("Desea realizar otra diferencia B - A?");
        pregunta=lector.next();
        }while (pregunta.equals("si"));     
    }
 public static void difsimet (){
     String conjA, conjB, pregunta;
     Scanner lector=new Scanner (System.in);
     do{
     System.out.println("Ingrese los valores del conjunto 'A'");
     System.out.println("Separados por comas (Ejemplo: 1, 2, 3)");
     conjA=lector.next();
     System.out.println("Ingrese los valores del conjunto 'B'");
     System.out.println("Separados por comas (Ejemplo: 4, 5, 6)");
     conjB=lector.next();
     Set<String> conjuntoA = new HashSet<>(Arrays.asList(conjA.replace(" ", "").split(",")));
     Set<String> conjuntoB = new HashSet<>(Arrays.asList(conjB.replace(" ", "").split(",")));
     Set<String> diferenciaSimetrica = new HashSet<>(conjuntoA); // copia de A
     diferenciaSimetrica.addAll(conjuntoB); // unión de A y B
     Set<String> tmp = new HashSet<>(conjuntoA);
     tmp.retainAll(conjuntoB); // intersección de A y B
     diferenciaSimetrica.removeAll(tmp); // elimina los elementos comunes
     System.out.println("Diferencia Simétrica A Δ B: " + diferenciaSimetrica);
     guardarArchivo(conjA, conjB, diferenciaSimetrica.toString());
     System.out.println("Desea realizar otra diferencia simetrica?");
        pregunta=lector.next();
        }while (pregunta.equals("si"));     
    }
 public static void guardarArchivo (String conjuntoA, String conjuntoB, String resultado){
         try {
        FileWriter file = new FileWriter("Resultados.txt", true); // true = modo agregar
        file.write("Conjunto A: " + conjuntoA + "\tConjunto B: " + conjuntoB + "\nResultado: " + resultado + "\n\n");
        file.close(); // cierra el archivo correctamente
        System.out.println("Datos correctamente guardados en 'Resultados.txt'");
    } catch (IOException e) {
        System.out.println("Error al guardar el archivo: " + e.getMessage());
    }
 }
}
