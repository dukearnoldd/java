
public class LuckyNumbers {
    
    private static int sumOfDigits(int num){
        int sumDigits = 0;
        sumDigits = num / 10; 
        sumDigits += sumDigits + (num %10); 
        return sumDigits;
     }    
    private static boolean isPrime(int num){
        if(num <2){
            return false; 
        }
        for(int i = 2; i < num; i++){
            if(num % i == 0){
                return false; 
            }

        }
        return true; 
    }

    public static void main (String[] args)
    {
        for(int i = 1; i <= 30; i ++)
        {
            if(isPrime(sumOfDigits(i))){
                System.out.println(i + " is a lucky number");
            }

        }
    }

}
