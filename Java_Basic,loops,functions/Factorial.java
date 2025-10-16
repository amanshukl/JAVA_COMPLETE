public class Factorial {//factorial 
    public static int factorial(int n){
        int f =1;
        for(int i =1;i<=n;i++){
             f = f*i;
        }
        return f;

    }
    public static int binCoeff(int n,int r){//binomial coeffcient
       int fact_n = factorial(n);
       int fact_r = factorial(r);
       int fact_nmr = factorial(n-r);

       int binCoeff = fact_n/(fact_r*fact_nmr);
       return binCoeff;





    }

    //function overLoading
    public static int sum1(int a,int b){
        return a+b;
    }
    //with 3 numbers
    public static int sum2(int a,int b,int c){
        return a+b+b;
    }

    //Prime number pr not?
    // public static boolean isPrime(int n){
    //     boolean isPrime = true;
    //     for(int i=2; i<=n-1; i++){
    //         if(n%i == 0){
    //             isPrime = false;
    //             break;
    //         }
    //     }
    //     return  isPrime; 

    // }

    public static boolean isPrime(int n){
        if (n <= 1) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }


    public static void primesInRange(int n){
        for(int i =2;i<=n; i++){
            if(isPrime(i)){//true
                System.out.print(i+" ");

            }
            System.out.println();

        }
    } 

    public static void main(String[]args){
        primesInRange(20);

    }



 
    
}
