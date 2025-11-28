import java.util.Scanner;
public class ThirdLargest {
      public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
            System.out.println("Enter the size");
            int n =sc.nextInt();
           System.out.println("Enter the elements:");
           int arr[] = new int[n];
           for(int i=1;i<n;i++){
            arr[i] =sc.nextInt();
           }
           System.out.println(largest(arr));
           
}
public static int largest(int arr[]){
    int largest = Integer.MIN_VALUE;
    int  secondlargest =  Integer.MIN_VALUE;
    int third = Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
        if(arr[i]>largest){
       
        secondlargest=largest;
        third=secondlargest;
          largest = arr[i];
        }
        else if(arr[i]<largest && arr[i]>secondlargest && secondlargest>third){
            secondlargest=arr[i];
            third = secondlargest;

        }

    }
    return third;

}

}
