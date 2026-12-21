
import java.util.Scanner;
public class InvisibleNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter number: ");
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.print(arr[i]);
            } else {
                int j = i + 1;
                if (arr[j] != arr[i]) {
                    System.out.print(arr[i] + " ");
                }
            }
        }

        sc.close();
    }
}
