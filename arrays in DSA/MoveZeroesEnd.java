import java.util.Scanner;
public class MoveZeroesEnd {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        
        System.out.println("Enter the elements:");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        moveZeroes(arr);

        System.out.println("Array after moving zeroes to the end:");
        for(int num : arr){
            System.out.print(num + " ");
        }
    }

    public static void moveZeroes(int arr[]){
        int j = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] != 0){
                // Swap only if i and j are different
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
    }
}
