package TCS_CodeVita;

import java.util.Scanner;

public class ASCII_Cencus {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        char[][] map = new char[R][C];
        for(int i=0; i<R; i++){
            String s = sc.next();
            map[i] = s.toCharArray();
        }
        int people = 0;
        for(int i=0; i<R; i++){
            for(int j=0; j<C; j++){
                if(map[i][j] == 'O'){
                    int Up = i;
                    int Down = i;
                    int Right = j;
                    int Left = j;
                    while(Up >= 0 && map[Up][j] != '-'){
                        Up--;
                    }
                    while(Down < R && map[Down][j] != '-'){
                        Down++;
                    }
                    while(Left >= 0 && map[i][Left] != '|'){
                        Left--;
                    }
                    while(Right < C && map[i][Right] != '|'){
                        Right++;
                    }
                    if(Up >= 0 && Down < R && Left >= 0 && Right < C){
                        people++;
                    }
                }
            }
        }
        System.out.println(people);
    }
}
