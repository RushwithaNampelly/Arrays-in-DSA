import java.util.Scanner;

public class ReverseArrayk {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
            System.out.println("Enter the size");

        int nums = sc.nextInt();
        //Declaring array
        int arr[] = new int [nums];
        System.out.println("enter elements");
        for(int i=0;i<nums;i++){
            arr[i] = sc.nextInt();

        }
        int k=sc.nextInt();
       reverse(arr, k);
       for(int num:arr){
        System.out.println(num);

       }
    }

       
        public static void reverse(int arr[],int k){
               int start=0;
               int end = k-1;
             while(start<end){
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end]=temp;
                start++;
                end--;
               }
        }
    }
