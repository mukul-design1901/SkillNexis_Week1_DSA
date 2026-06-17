package skillnexis.week1.mukul;

import java.util.Scanner;

public class LinearSearch {
    static void main() {
        int[] a = {4, 5, 6, 7, 8};
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the target number" );
        int target = sc.nextInt();

        for (int i = 0; i<a.length; i++){
            if (a[i] == target){
                System.out.println(i);
            }
        }



    }
}
