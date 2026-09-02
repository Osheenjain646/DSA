package Lecture49;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
// Recursion , Bitmasking , Complete Search , Tree Traversal ( Depth-First Search )
public class travelling_salesman_problem {

    public static int minCostBrute(int[][]distance , int n , int start , int currentCity , int visited){
        if(visited == (1<<n)-1){
            return distance[currentCity][start];
        }

        int cost = Integer.MAX_VALUE;
        for(int city=0; city<n; city++){
            if( (visited & (1<<city)) == 0 ){
                int currentPathCost = distance[currentCity][city] + minCostBrute(distance , n , start , city , visited|(1<<city));
                cost = Math.min(cost , currentPathCost);
            }
        }
        return cost;
    }

    public static void main(String[] args) {
        int[][] distance = {
                {0, 10, 40, 55, 70, 85, 90, 65, 75, 60, 50,},
                {10, 0, 15, 80, 65, 75, 60, 85, 70, 55, 45,},
                {40, 15, 0, 12, 75, 65, 80, 70, 85, 60, 55,},
                {55, 80, 12, 0, 18, 70, 65, 90, 75, 85, 60,},
                {70, 65, 75, 18, 0, 20, 85, 70, 80, 65, 90,},
                {85, 75, 65, 70, 20, 0, 25, 75, 90, 80, 65,},
                {90, 60, 80, 65, 85, 25, 0, 14, 75, 90, 80,},
                {65, 85, 70, 90, 70, 75, 14, 0, 16, 75, 85,},
                {75, 70, 85, 75, 80, 90, 75, 16, 0, 19, 70,},
                {60, 55, 60, 85, 65, 80, 90, 75, 19, 0, 17,},
                {50, 45, 55, 60, 90, 65, 80, 85, 70, 17, 0},
        };
        int n = distance.length;
        System.out.print("The minimum cost for salesman to travel all cities and come back to " + 1 +" city is ");
        System.out.println(minCostBrute(distance , n , 0 , 0 , 1));
    }
}
