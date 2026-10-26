import java.lang.Math;

public class CoinToss {
    public static void main(String[] args) {
        int randomNum = (int)(Math.random() * 2);
        if (randomNum ==0){
            System.out.println("It's Tails"); 
        }
        else{ 
            System.out.println("It's Heads");
        }
}
}

