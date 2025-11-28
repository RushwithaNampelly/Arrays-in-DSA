import java.util.Scanner;
public class ArraySum {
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
        //print the array elements
        for(int n:arr){
            System.out.println(n);

        }
        int sum =0 ;


        for(int n:arr){
            sum+=n;
       

        }
        System.out.println(sum);

    }
}
    

