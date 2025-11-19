import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {

        InsertionSort insert = new InsertionSort();

        int[] temp = {10,34,32,46,60,12,18};

        System.out.println("Arreglo Original: "+Arrays.toString(temp));

        insert.sort(temp);

        int min = temp[0];

        int max = temp[temp.length-1];

        int rango = max - min;

        System.out.println("Temperatura Máxima: "+max);
        System.out.println("Temperatura Mínima: "+min);
        System.out.println("Rango: "+rango);

        int limiteMax = Math.min(3, temp.length);

        System.out.print("Top 3 más altas: ");

        for (int i = temp.length - 1; i >= temp.length - limiteMax; i--) {
        System.out.print(temp[i] + " ");
        }
        System.out.println();

        int limitMin = Math.min(3, temp.length);

        System.out.print("Top 3 más bajas: ");
        for (int i = 0; i < limitMin; i++) {
            System.out.print(temp[i] + " ");
        }
    }
}