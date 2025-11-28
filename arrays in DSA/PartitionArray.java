import java.util.Scanner;
public class PartitionArray {
    public static void main(String[] args) {
         Scanner sc = new Scanner (System.in);
            System.out.println("Enter the size");

        int nums = sc.nextInt();
        //Declaring array
        int arr[] = new int [nums];
        System.out.println("enter elements");
        for(int i=0;i<nums;i++){
            arr[i] = sc.nextInt();

        }
        Array(arr);
        for(int value:arr){
            System.out.println(value);
        }
    }
        public static void Array(int arr[]){
             int index=0;
            for(int i=0;i<arr.length;i++){
               
                if(arr[i]%2==0){
                   int temp = arr[i];
                   arr[i] = arr[index];
                   arr[index] = temp;
                   index++;
            }
        
    }
    
}
}
