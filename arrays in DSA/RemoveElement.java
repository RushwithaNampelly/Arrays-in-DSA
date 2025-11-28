import java.util.Scanner;
public class RemoveElement {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        int ele = sc.nextInt();
        int n = sc.nextInt();
       

        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
            int k  = remove(arr, ele);
        for(int i=0;i<k;i++){
            System.out.println(arr[i]+" ");


        }

           
        }
        public static int remove(int arr[] ,int ele){
            int k =0;
            for(int i=0;i<arr.length;i++){
                if(arr[i]!=ele){
                    arr[k] =arr[i]; 
                    k++;
                }

            }
            return k ;


        }

    
    
}
