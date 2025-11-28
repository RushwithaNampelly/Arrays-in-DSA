import java.util.Scanner;
public class CountEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
      
    }

      public static void EvenOdd(int arr[]){
        int EvenCount=0;
        int OddCount=0;
        int num = arr.length;
        for(int i=0;i<num;i++){
            if(arr[i]%2==0){
                EvenCount++;
            }
            else if(arr[i]%2!=0){
                OddCount++;
            }
          

        }
        System.out.println(EvenCount);
        System.out.println(OddCount);
}
}