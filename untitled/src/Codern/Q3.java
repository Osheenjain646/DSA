package Codern;

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int h = sc.nextInt();
        int c = sc.nextInt();
        if(h>=n) {
            System.out.println(Math.pow(n, 2));
        } else if ((h+c)>=n) {
            System.out.println(Math.pow(n , 2));
        }else {
            long enjoyment = (long) Math.pow((h+c),2);
            int rem = n - (h+c);
            int pair = rem/h;
            if (pair%2==0){
                int val = pair/2;
                enjoyment = enjoyment + (long) (((long) Math.pow(h ,2))*val);
            }else {
                int val = pair/2;
                enjoyment = enjoyment + (long) (((long) Math.pow(h , 2))*val);
                enjoyment = enjoyment + ((long) Math.pow((h/2),2)*val);
            }
            System.out.println(enjoyment);
        }
    }
}
