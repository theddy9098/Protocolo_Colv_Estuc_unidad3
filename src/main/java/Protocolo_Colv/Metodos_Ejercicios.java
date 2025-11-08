package Protocolo_Colv;

import java.util.stream.IntStream;

public class Metodos_Ejercicios {

    public static String detectarOrden(int[] arr) {
        boolean ascendente = IntStream.range(0, arr.length - 1)
                .allMatch(i -> arr[i] <= arr[i + 1]);

        boolean descendente = IntStream.range(0, arr.length - 1)
                .allMatch(i -> arr[i] >= arr[i + 1]);

        if (ascendente) return "Ascendente";
        else if (descendente) return "Descendente";
        else return "Desordenado";
    }

    public static boolean esAritmetica(int[] arr) {
        if (arr.length < 2) return false;
        return IntStream.range(1, arr.length - 1)
                .allMatch(i -> arr[i + 1] - arr[i] == arr[1] - arr[0]);
    }


    public static boolean esGeometrica(int[] arr) {
        if (arr.length < 2 || arr[0] == 0) return false;
        return IntStream.range(1, arr.length - 1)
                .allMatch(i -> arr[i] != 0 && (double) arr[i + 1] / arr[i] == (double) arr[1] / arr[0]);
    }


    public static int[] convertirListaASArreglo(SinglyLinkedList<Integer> lista) {
        int[] arr = new int[lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            arr[i] = lista.get(i);
        }
        return arr;
    }

    public static int[] convertirListaADArreglo(DoublyLinkedList<Integer> lista) {
        int[] arr = new int[lista.size()];
        Node<Integer> actual = lista.getHead();
        int i = 0;
        while (actual != null) {
            arr[i++] = actual.data;
            actual = actual.next;
        }
        return arr;
    }
}
