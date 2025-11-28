import java.util.Scanner;
public class RotateLeftByK {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   
        int[] arr = new int[n];
        
        // Input array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();   

        rotateLeft(arr,k);

        // Output rotated array
        for (int val : arr) {
            System.out.print(val + " ");
        }
    }
        public static void reverse(int arr[],int start,int end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;


        }
        public static void rotateLeft(int arr[],int k){
            int n =arr.length;
            reverse(arr,0,k-1);
            reverse(arr,k-1,n-k);
            reverse(arr,0,n-1);

        }


    }


