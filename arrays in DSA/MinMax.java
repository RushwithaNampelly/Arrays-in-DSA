import java.util.Scanner;

public class MinMax {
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
         int max = arr[0], min= arr[0];
         for(int i =1;i<nums;i++){
            if(arr[i]> max){
                max = arr[i];
            }if(arr[i]<min){
                min=arr[i];
            }
            }

System.out.println("Maximum value: " + max);
System.out.println("Minimum value: " + min);



         }
}
