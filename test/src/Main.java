import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] array = new int[n];
        for(int i=0; i< array.length;i++){
            array[i] = scanner.nextInt();
            //System.out.print(array[i] + " ");
        }
        for(int i=0; i< array.length;i++){
            for(int j=0; j< array.length-1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }

        }
        for(int i=0; i < array.length;i++){
            System.out.print(array[i] + " ");
        }

    }
}