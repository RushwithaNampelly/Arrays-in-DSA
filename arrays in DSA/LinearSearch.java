import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int index=-1;
        System.out.println("Eneter element to search");
        int x =sc.nextInt();
       int  count=0;
        for(int i=0;i<n;i++){
           if( arr[i] ==x){
            count+=i;
            break;
           }
        }
        System.out.println(count);


    }
    
}
