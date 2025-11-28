import java.util.*;
public class FirstNegative {
    public static void FirstNegative(int arr[],int k){
        int n = arr.length;
        Queue<Integer> q = new LinkedList<>();
        int start=0,end=0;
        while(end <n){
            if(arr[end] <0){
                q.add(end);
            }
        }
    }
}
