/*import java.util.Scanner;
public class RotateOneByOne {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] =new int [n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();

        }
      
    
        int start = arr[0];
        for(int i=0;i<arr.length-1;i++){
            arr[i] = arr[i+1];
                }

                 arr[arr.length-1]=start;
  for(int value:arr){
            System.out.println(value);
        }
        




    }
}/* */

import java.util.ArrayList;

import java.util.*;
public class RotateOneByOne {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();

        List<Integer>list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(sc.nextInt());
        }
        Collections.rotate(list,-1);
        System.out.println(list);

    }
}

