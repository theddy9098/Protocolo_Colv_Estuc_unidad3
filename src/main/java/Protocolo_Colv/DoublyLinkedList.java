package Protocolo_Colv;

public class DoublyLinkedList <T>{
    private Node<T> head; // Primer nodo
    private Node<T> tail; // Último nodo
    private int size;     // Tamaño de la lista

    public DoublyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // Agregar al inicio
    public void addFirst(T value) {
        Node<T> newNode = new Node<>(value);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.Prev = newNode;
            head = newNode;
        }
        size++;
    }

    // Agregar al final
    public void addLast(T value) {
        Node<T> newNode = new Node<>(value);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.Prev = tail;
            tail = newNode;
        }
        size++;
    }

    // Eliminar primer nodo
    public T removeFirst() {
        if (isEmpty()) throw new RuntimeException("Lista vacía");
        T data = head.data;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.Prev = null;
        }
        size--;
        return data;
    }

    // Eliminar último nodo
    public T removeLast() {
        if (isEmpty()) throw new RuntimeException("Lista vacía");
        T data = tail.data;
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.Prev;
            tail.next = null;
        }
        size--;
        return data;
    }

    // Verificar si está vacía
    public boolean isEmpty() {
        return head == null;
    }

    // Tamaño
    public int size() {
        return size;
    }

    // Mostrar lista hacia adelante
    public void printForward() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.data + " ⇄ ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Mostrar lista hacia atrás
    public void printBackward() {
        Node<T> current = tail;
        while (current != null) {
            System.out.print(current.data + " ⇄ ");
            current = current.Prev;
        }
        System.out.println("null");
    }
    public Node<T> getHead() {
        return head;
    }
}
