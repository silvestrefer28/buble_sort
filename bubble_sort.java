import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class bubble_sort {

    // Método Bubble Sort
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean cambio;

        for (int i = 0; i < n - 1; i++) {
            cambio = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    cambio = true;
                }
            }

            if (!cambio) break;
        }
    }

    public static void main(String[] args) {
        try {
            // Leer números del archivo
            File file = new File("numeros.txt");
            Scanner sc = new Scanner(file);
            ArrayList<Integer> lista = new ArrayList<>();

            while (sc.hasNextInt()) {
                lista.add(sc.nextInt());
            }
            sc.close();

            // Convertir a arreglo
            int[] arr = new int[lista.size()];
            for (int i = 0; i < lista.size(); i++) {
                arr[i] = lista.get(i);
            }

            // Ordenar con BubbleSort
            bubbleSort(arr);

            // Guardar en salida.txt
            FileWriter fw = new FileWriter("salida.txt");
            for (int num : arr) {
                fw.write(num + "\n");
            }
            fw.close();

            System.out.println("Ordenamiento completado. Revisa salida.txt.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
