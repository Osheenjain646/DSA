package Lecture17;

public class GCD_another {
    public static int gcd(int a , int b){
        while(b!=0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args){
        System.out.println(gcd(6 , 9));
    }
}
