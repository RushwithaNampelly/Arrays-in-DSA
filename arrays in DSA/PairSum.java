import java.util.Arrays;
import java.util.Scanner;
public class PairSum {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]= new int[n] ;   
          for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();

        }
        int target = sc.nextInt();
        Arrays.sort(arr);
        boolean result = sum(arr,target);
        System.out.println(result);
    }


        public static boolean sum(int arr[] , int target){
        int start=0,end = arr.length-1;
    
     while(start<end){
        int sum = arr[start]+arr[end];
        if(sum==target){
           return true;
        }
        else if(sum<target){
            start++;
        }
        else{
            end--;
        }
           
            

        }
        return false;


    }
}
