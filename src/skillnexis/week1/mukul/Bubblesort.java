package skillnexis.week1.mukul;

import java.util.Arrays;

public class Bubblesort {
    static void main() {
        int[] a = {25,3,50,8,20,4,0};

        System.out.println(Arrays.toString(a));
    }
    static int sort(int[] a){
        for (int i = 0; i<a.length; i++){
            for (int j = i+1; j<a.length; j++){
                if (a[i] > a[j]){
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        return a[a.length-1];
    }
}
