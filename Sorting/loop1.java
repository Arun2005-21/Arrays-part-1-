package Sorting;
import java.util.Scanner;

public class loop1 {

    public static void printArray1(int arr[] , int res[]){
        int F = 0;
        int L = arr.length-1;
        for(int i=F; i<arr.length; i++){
            for(int j=L; j<arr.length; j++){
                int temp = arr[L];
                arr[L] = arr[F];
                arr[F] = temp;
                F++;
                L--;
            }
            for(int k=0; i<res.length; i++){
                res[k] = arr[i];
                System.out.print(res[k] + " ");
            }
        }
    }
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr  = new int[n];
        int [] res = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        
         
        
        
        printArray1(arr, res);
    }
    
}
