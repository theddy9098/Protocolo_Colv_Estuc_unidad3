package Protocolo_Colv;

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
        System.out.println("\n");
        list.removeFirst();
        list.printList();
        System.out.println("\n");
        list.removeLast();
        list.printList();
        System.out.println("El numero en la pocicion 1:"+list.get(1));
    }
}