import java.util.Scanner;

public class userinputarray {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i< size; i++){
            arr[i] = scanner.nextInt();
        }

        System.out.print("You entered: ");
        for (int num : arr){
            System.out.print(num + " ");
        }

        scanner.close();
    }
}