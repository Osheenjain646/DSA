package Lecture45.SubSequencesGenerator;

import java.util.ArrayList;

public class usingBitManipulation {

    public static void produce(int binaryBit , int[] arr){
        int n = arr.length-1;
        ArrayList<Integer> list = new ArrayList<>();
        while (binaryBit>0){
            int lastBit = (binaryBit&1);
            if (lastBit==1){
                list.add(0 , arr[n]);
            }
            n--;
            binaryBit=binaryBit>>1;
        }
        System.out.println(list);
    }

    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int n = arr.length;

        int SubSets = (1<<n);

        for (int i=0; i<SubSets; i++){
            produce(i , arr);
        }
    }
}
