package TCS_CodeVita;

import java.util.Arrays;
import java.util.Scanner;

public class Rainy_Campus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int P = sc.nextInt();
        int M = sc.nextInt();
        int[][] timeTable = new int[P][M];
        for(int i=0; i<P; i++){
            for(int j=0; j<M; j++){
                timeTable[i][j] = sc.nextInt();
            }
        }
        int[] total = new int[N + 1];
        Arrays.fill(total , 0);
        int[] departure = new int[N + 1];
        int[] arrival = new int[N + 1];
        Arrays.fill(departure , 0);
        Arrays.fill(arrival , 0);
        for(int j=1; j<M; j++){
            for(int i=0; i<P; i++){
                if(timeTable[i][j] != timeTable[i][j - 1] && timeTable[i][j] != 0){
                    int k = j - 1;
                    while(k>=0 && timeTable[i][k] == 0){
                        k--;
                    }
                    if(k >= 0 && timeTable[i][k] != timeTable[i][j]){
                        departure[timeTable[i][k]]++;
                    }
                }
            }
            for(int k=1; k<=N; k++){
                total[k] = Math.max(total[k] , (departure[k] - arrival[k]));
            }
            for(int i=0; i<P; i++){
                if(timeTable[i][j] != timeTable[i][j - 1] && timeTable[i][j] != 0){
                    int k = j - 1;
                    while(k>=0 && timeTable[i][k] == 0){
                        k--;
                    }
                    if(k >= 0 && timeTable[i][k] != timeTable[i][j]) {
                        arrival[timeTable[i][j]]++;
                    }
                }
            }
        }
        int sum = 0;
        for(int i=1; i<=N; i++){
            sum += total[i];
        }
        System.out.println(sum);
    }
}
