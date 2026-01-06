package com.mycompany.listasdina;

// Importamos la ventana que está en el otro paquete
//import vista.Lista;

public class Listasdina {

    public static void main(String[] args) {
//        
//        Lista ventana = new Lista();
//        ventana.setVisible(true);
//        
//    }
    
//    Resolver los siguientes ejercicios y subir a esta asignación el repositorio respectivo:
//Ejercicio 1:
//Realizar un programa que inicialice una lista con 10 valores aleatorios 
//(del 1 al 10) y posteriormente muestre en pantalla cada elemento de la lista
//junto con su cuadrado y su cubo.
//    int[] lista1 = new int[10];
//    for (int i = 0; i < 10; i++) {
//        lista1[i] = (int) (Math.random() * 10 + 1);
//        System.out.println("Número: " + lista1[i] + 
//                           " Cuadrado: " + (int)Math.pow(lista1[i], 2) + 
//                           " Cubo: " + (int)Math.pow(lista1[i], 3));
//    }
//    }
   
//Ejercicio 2:

//Crea una lista e inicializala con 5 cadenas de caracteres leídas por teclado. 0
//Copia los elementos de la lista en otra lista pero en orden inverso,
//y muestra sus elementos por la pantalla.
         
//    String[] listaOriginal = new String[5];
//    String[] listaInversa = new String[5];
//    for (int i = 0; i < 5; i++) {
//        listaOriginal[i] = javax.swing.JOptionPane.showInputDialog("Ingrese palabra " + (i + 1));
//    }
//    for (int i = 0; i < 5; i++) {
//        listaInversa[i] = listaOriginal[4 - i];
//        System.out.println("Invertida: " + listaInversa[i]);
//    }
//    }
//Ejercicio 3:

//Se quiere realizar un programa que lea por teclado las 5 notas obtenidas por un alumno
//(comprendidas entre 0 y 10). A continuación debe mostrar todas las notas, la nota media, la nota más 
//alta que ha sacado y la menor.
//     double[] notas = new double[5];
//    double suma = 0;
//    for (int i = 0; i < 5; i++) {
//        notas[i] = Double.parseDouble(javax.swing.JOptionPane.showInputDialog("Ingrese nota " + (i + 1)));
//        suma += notas[i];
//    }
//    double max = notas[0];
//    double min = notas[0];
//    for (double n : notas) {
//        if (n > max) max = n;
//        if (n < min) min = n;
//    }
//    System.out.println("Media: " + (suma / 5) + " | Max: " + max + " | Min: " + min);
//}
//Ejercicio 4

//Programa que declare una lista y la vaya llenando de números hasta que introduzcamos
//un número negativo. Entonces se debe imprimir el vector 
//(sólo los elementos introducidos).
//    int[] lista = new int[25]; 
//    int contador = 0;
//    int auxiliar = 0;
//    while (auxiliar >= 0) {
//        auxiliar = Integer.parseInt(javax.swing.JOptionPane.showInputDialog("Ingrese número negativo para parar:"));
//        if (auxiliar >= 0) {
//            lista[contador] = auxiliar;
//            contador++;
//        }
//    }
//    for (int i = 0; i < contador; i++) {
//        System.out.print(lista[i] + " ");
//    }
//    System.out.println();
//    }
//Ejercicio 5
//Hacer un programa que inicialice una lista de números con valores aleatorios (10 valores),
////y posterior ordene los elementos de menor a mayor.
//int[] listaOrden = new int[10];
//    for (int i = 0; i < 10; i++) {
//        listaOrden[i] = (int) (Math.random() * 10 + 1);
//    }
//    for (int i = 0; i < 9; i++) {
//        for (int j = 0; j < 9; j++) {
//            if (listaOrden[j] > listaOrden[j + 1]) {
//                int temp = listaOrden[j];
//                listaOrden[j] = listaOrden[j + 1];
//                listaOrden[j + 1] = temp;
//            }
//        }
//    }
//    for (int n : listaOrden) System.out.print(n + " ");
//    System.out.println();
//    }
//    
//Ejercicio 6

//Crea un programa que pida un número al usuario un número de mes (por ejemplo, el 4)
//y diga cuántos días tiene (por ejemplo, 30) y el nombre del mes. Debes usar listas. 
//Para simplificarlo vamos a suponer que febrero tiene 28 días.
//    String[] nombresMeses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
//    int[] diasMeses = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
//    int numMes = Integer.parseInt(javax.swing.JOptionPane.showInputDialog("Número de mes (1-12)"));
//    System.out.println("Mes: " + nombresMeses[numMes - 1] + " | Días: " + diasMeses[numMes - 1]);
//    }
//Ejercicio 7

//Programa que declare tres listas ‘lista1’, ‘lista2’ y ‘lista3’ de cinco enteros cada uno,
//pida valores para ‘lista1’ y ‘lista2’ y calcule lista3=lista1+lista2.
    int[] lista1 = new int[5];
    int[] lista2 = new int[5];
    int[] lista3 = new int[5];
    for (int i = 0; i < 5; i++) {
        lista1[i] = Integer.parseInt(javax.swing.JOptionPane.showInputDialog("Lista 1"));
        lista2[i] = Integer.parseInt(javax.swing.JOptionPane.showInputDialog("Lista 2"));
        lista3[i] = lista1[i] + lista2[i];
        System.out.println("Suma Pos " + i + ": " + lista3[i]);
    }
    }
}