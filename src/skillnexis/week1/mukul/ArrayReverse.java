package skillnexis.week1.mukul;

import java.util.Arrays;

public class ArrayReverse {
    static void main() {
        int[] a = {1, 2, 3, 4, 5};


        int left = 0;
        int right = a.length - 1;

        while (left < right) {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
        System.out.println(Arrays.toString(a));
    }
}

