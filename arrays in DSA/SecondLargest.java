import java.util.Scanner;

public class SecondLargest {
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
        System.out.println(second(arr));
        


}
public static int second(int arr[]){
   int largest = Integer.MIN_VALUE;
   int second = Integer.MIN_VALUE;
   for(int i=0;i<arr.length;i++){
    if(arr[i]>largest){
         second = largest;
        largest = arr[i];

    }
    else if(arr[i]<largest && arr[i] > second ){
        second = arr[i];
    }
   }
   return second;
   
}
}
