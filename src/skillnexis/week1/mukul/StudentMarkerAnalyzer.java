package skillnexis.week1.mukul;

import java.util.Arrays;
import java.util.Scanner;

public class StudentMarkerAnalyzer {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of students");
        int n = sc.nextInt();
        System.out.println("enter marks of students");
        int[] a= new int[n];

        for (int i = 0; i <n; i++){
            a[i] = sc.nextInt();
        }
        System.out.println("Marks of students respectively are");
        System.out.println(Arrays.toString(a));

        System.out.println("Marks of student in increaing order");
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {

            if (a[j] > a[j + 1]) {
                int temp = a[j];
                a[j] = a[j + 1];
                a[j + 1] = temp;
            }
        }
            }
        System.out.println(Arrays.toString(a));

        //TO print top 3 students marks
        System.out.print("The top 3 students of class are: ");
        for (int i = n-1; i>=n-3; i--){
            if (i>=0){
                System.out.println(a[i]);
            }
        }
        int average = avg(a);
        System.out.print("The average marks 0f students are: ");
        System.out.println(average);
    }

    static int avg(int[] a){
        int sum=0;
        for (int i=0;i<a.length;i++){
            sum+=a[i];
        }
        int avg=sum/a.length;
        return avg;
    }
}
