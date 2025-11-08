package Protocolo_Colv;

public class Node<T> {
    T data;
    Node<T> next;
    Node<T> Prev;

    public Node(T data){
        this.data = data;
        this.next = null;
        this.Prev = null;

    }
    public String toString(){
        return data.toString();
    }
}
