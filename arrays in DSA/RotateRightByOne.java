import java.util.Scanner;
public class RotateRightByOne {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<arr.length-1;i++){
            arr[i] =sc.nextInt();

        }
        int end =arr[arr.length-1];
        for(int i=arr.length-1;i>0;i--){
            arr[i] = arr[i-1];

        }
        arr[0] = end;
        for(int value:arr){
            System.out.println(value);
        }

    }
    
}
