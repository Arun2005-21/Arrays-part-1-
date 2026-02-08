package Sorting;

public class loopRotation {

    public static void rotationArray( int arr[]) {
        int k=3;
        int t=arr[i];
        while (k != 0) {
            for(int i = arr.length-2; i<arr.length; i--){
                arr[i+1] = arr[i];
            }
            arr[0] = t;
            k--;
            
        }
    
        

    }
    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 4, 5};
        
 
        rotationArray(arr);
        


        }
    
}
