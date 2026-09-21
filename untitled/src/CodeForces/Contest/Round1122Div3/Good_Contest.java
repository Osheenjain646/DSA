package CodeForces.Contest.Round1122Div3;

import java.util.Scanner;

public class Good_Contest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t>0){

            int n = sc.nextInt();
            int a1 = sc.nextInt();
            int a2 = sc.nextInt();
            int a3 = sc.nextInt();
            a1 = Math.min(a1 , a2);
            a1 = Math.min(a1 , a3);
            System.out.println(n-a1);
            t--;
        }
    }
}
