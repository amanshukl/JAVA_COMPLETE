package ARRAYS;
public class Maxsubarrays{
    public static void maxSubarrays(int numbers[]){
        int currsum = 0 ;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[numbers.length];
        prefix[0] = numbers[0];

        //calculate prefix array
        for(int i= 1; i<prefix.length;i++){
            prefix[i] = prefix[i-1] + numbers[i] ;

        }

        for(int i = 0;i<=numbers.length;i++){
            int start = i;
        
            for(int j=1;j<numbers.length;j++){
                int end = j;
                currsum = start == 0? prefix [end] :  prefix[end] - prefix[start-1];
                //Bruteforce approach
                    // for(int k = start;k<=end;k++){
                    //     currsum += numbers[k];
                    // }
                    
                    
                

                    if(maxSum < currsum){
                        maxSum = currsum;
                    }
            }
            
        }
        System.out.println("Max sum is :" + maxSum);
    }


    




    public static void main(String[]args){
       int numbers [] = {1,-2,6,-1,3};
       maxSubarrays(numbers);

    }
}