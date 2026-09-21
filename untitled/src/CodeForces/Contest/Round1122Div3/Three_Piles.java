package CodeForces.Contest.Round1122Div3;

import java.util.Scanner;

public class Three_Piles {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t>0){

            long a = sc.nextInt();
            long b = sc.nextInt();
            long c = sc.nextInt();
            long currDiff = Math.abs(a-b);
            if(Math.abs((a+c)-b)>currDiff){
                a+=c;
            }
            System.out.println(Math.abs(a-b));

            t--;
        }
    }
}
