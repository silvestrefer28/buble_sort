import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class bubble_sort {

    // Método Bubble Sort (se agrega en el commit 2)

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

            // Aquí se llamará BubbleSort después (commit 2)

            // Aquí se guardará en salida.txt (commit 3)

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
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

        }
    }
}
