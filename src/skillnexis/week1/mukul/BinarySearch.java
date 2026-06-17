package skillnexis.week1.mukul;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
        int target = 3;
        System.out.println(search(a, target));
    }

    static int search(int[] a, int target) {
        int s = 0;
        int e = a.length - 1;
        int mid = s + (e - s) / 2;
        while (s <= e) {

            if (a[mid] < target) {
                s = mid + 1;
            } else if (a[mid] > target) {
                e = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}

