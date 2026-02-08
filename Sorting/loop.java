package Sorting;

import java.util.Scanner;

public class loop {
    public static void printArray(int arr[]){
        int first = 0;
        int last = arr.length-1;
        int p = 0;
        
       while (first < last) {
        if(arr[first] != arr[last] ){
           
            p++;

            break;
        }
        first++;
        last--;  
             
       }
       
      if(p == 0){
        System.out.println("pal");
      }else{
        System.out.println("Np");
      }
        

    }
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr  = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
         
        
        
        printArray(arr);
       
            
            
    }

    
}
