import java.util.Scanner;
public class RemoveDuplicates {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int [] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int newLength = remove(arr, n);
        for(int i=0;i<newLength;i++){
            System.out.println(arr[i]+" ");
        }

    }
    public static int remove(int arr[],int n){
        if(n==0) return 0;
        int i=0;
        for(int j=1;j<n;j++){
            if(arr[j]!=arr[i]){
                i++;
                arr[i] = arr[j];
            }
        }
        return i+1;
    }
}
