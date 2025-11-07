package Protocolo_Colv;


public class SinglyLinkedList <T> {
    private Node<T> head; // Primer nodo
    private int size;     // Cantidad de elementos

    public SinglyLinkedList() {
        head = null;
        size = 0;
    }

    // Agregar al inicio
    public void addFirst(T value) {
        Node<T> newNode = new Node<>(value);
        newNode.next = head;
        head = newNode;
        size++;
    }

    // Agregar al final
    public void addLast(T value) {
        Node<T> newNode = new Node<>(value);
        if (isEmpty()) {
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // Eliminar el primero
    public T removeFirst() {
        if (isEmpty()) throw new RuntimeException("Lista vacía");
        T data = head.data;
        head = head.next;
        size--;
        return data;
    }

    // Eliminar el último
    public T removeLast() {
        if (isEmpty()) throw new RuntimeException("Lista vacía");
        if (head.next == null) {
            T data = head.data;
            head = null;
            size--;
            return data;
        }
        Node<T> current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        T data = current.next.data;
        current.next = null;
        size--;
        return data;
    }

    // Obtener elemento por índice
    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    // Verificar si está vacía
    public boolean isEmpty() {
        return head == null;
    }

    // Tamaño
    public int size() {
        return size;
    }

    // Vaciar la lista
    public void clear() {
        head = null;
        size = 0;
    }

    // Mostrar elementos
    public void printList() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.data + " → ");
            current = current.next;
        }
        System.out.println("null");
    }



}
