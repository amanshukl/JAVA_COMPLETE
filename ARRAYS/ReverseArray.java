package ARRAYS;

public class ReverseArray {
public static void reverse(int numbers[]){
    int first = 0, last = numbers.length -1;

    while(first < last){
        int temp = numbers[first];
        numbers[last] = numbers[first];
        numbers[first] = temp;
        

        first++;
        last--;

    }
}




    public static void main(String[] args){
        int arr[] ={2,4,6,8,10};
        reverse(arr);
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        System.out.println();

    }
    
}
