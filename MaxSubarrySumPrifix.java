public class MaxSubarrySumPrifix {

  
     public static void printMaxSubarraySum( int numbers[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int Prefix[] =  new int [numbers.length];

        Prefix[0] = numbers[0];

        for (int i=1; i< Prefix.length; i++){
             Prefix[i] = Prefix[i-1] + numbers[i];
        } 

        for(int i=0; i<numbers.length; i++){
            int start = i;
        for(int j=i; j<numbers.length; j++){
            int end = j;
            currSum = 0;

            currSum = start ==0 ? Prefix[end]: Prefix[end] - Prefix[start-1];
            
          
            if(maxSum <currSum){
                maxSum = currSum;
            }
           
            
        }  
            
        }
         System.out.println("Maximum sum :" + maxSum);


    }
    public static void main(String[] args) {
        int numbers[] = {2, 4, 6, 8, 10};

        printMaxSubarraySum(numbers);
    }
    


    
}
