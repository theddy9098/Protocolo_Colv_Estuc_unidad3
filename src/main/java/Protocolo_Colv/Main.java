package Protocolo_Colv;



import static Protocolo_Colv.Metodos_Ejercicios.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Lista simple");
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        // Agregar elementos
        list.addFirst(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(7);
        list.addLast(8);
        list.addLast(9);
        list.printList();
        //Llamar metodos de la clase SinglyLinkedList
        list.removeFirst();
        list.printList();
        list.removeLast();
        list.printList();
        System.out.println("El numero en la pocicion 1:"+list.get(1));

        int[] arregloSimple = convertirListaASArreglo(list);
        // Llamar los métodos
        System.out.println("Orden: " + detectarOrden(arregloSimple));
        for( int i:arregloSimple)
            System.out.println(i);
        if (esAritmetica(arregloSimple)) {
            System.out.println("El arreglo es una progresión aritmética.");
        } else if (esGeometrica(arregloSimple)) {
            System.out.println("El arreglo es una progresión geométrica.");
        } else {
            System.out.println("El arreglo no cumple ninguna progresión.");
        }
        System.out.println("\n");

        System.out.println("Lista doble");
        DoublyLinkedList<Integer> list2 = new DoublyLinkedList<>();
        list2.addFirst(1);
        list2.addLast(2);
        list2.addLast(3);
        list2.addLast(4);
        list2.addLast(7);
        list2.addLast(8);
        list2.addLast(9);
        list2.addLast(5);
        list2.printForward();
        list2.printBackward();
        System.out.println("\n");
        list2.removeFirst();
        list2.printForward();
        list2.removeLast();
        list2.printForward();

        int[] arregloDoble = convertirListaADArreglo(list2);

        // Llamar los métodos
        System.out.println("Orden: " + detectarOrden(arregloDoble));
        for( int i:arregloDoble)
            System.out.println(i);
        if (esAritmetica(arregloDoble)) {
            System.out.println("El arreglo es una progresión aritmética.");
        } else if (esGeometrica(arregloDoble)) {
            System.out.println("El arreglo es una progresión geométrica.");
        } else {
            System.out.println("El arreglo no cumple ninguna progresión.");
        }
    }

}