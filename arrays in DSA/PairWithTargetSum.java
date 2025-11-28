
import java.util.Scanner;

public class PairWithTargetSum {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]= new int[n] ;   
          for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();

        }
        int target = sc.nextInt();
       
    
        sum(arr, target);
    }


        public static void sum(int arr[] , int target){
        int start=0,end = arr.length-1;
         boolean found = false;
    
     while(start<end){
        int sum = arr[start]+arr[end];
        if(sum==target){
            System.out.println(arr[start]+"+"+arr[end]);
              found =true;
              start++;
              end--;
        }
        else if(sum<target){
            start++;
        }
        else{
            end--;
        }
           
            

        }
        if(!found){
                    System.out.println("no pairs found");
        }
        


    }
}


