import java.util.Scanner;

public class Ass1 {
    //task1
    static void printDig(int n){
        if (n==0) return;
        printDig(n/10);
        System.out.println(n%10);
    }

    //task2
    static int sumArray(int[] arr, int n){
        if (n==0) return 0;
        return arr[n-1]+sumArray(arr, n-1);
    }

    //task3
    static boolean Prime(int n,int i){
        if (n<=2) return (n==2);
        if (n%i ==0) return false;
        if (i*i>n) return true;
        return Prime(n, i+1);
    }

    //task4
    static int factorial(int n){
        if (n<=1) return 1;
        return n* factorial(n-1);
    }

    //task5
    static int fibonacci(int n){
        if(n<=1) return n;
        return fibonacci(n-1)+fibonacci(n-2);
    }

    //task6
    static int power(int a, int n){
        if (n==0) return 1;
        return a * power(a, n-1);
    }

    //task7
    static void reverse(int n, Scanner sc){
        if (n==0) return;
        int num= sc.nextInt();
        reverse(n-1, sc);
        System.out.println(num+" ");
    }

    //task 8
    static boolean onlyNum(String s,int index){
        if (index==s.length()) return true;
        char c=s.charAt(index);
        if (c< '0'|| c>'9') return false;
        return onlyNum(s, index+1);
    }

    //task9
    static int countChars(String s){
        if (s.equals("")) return 0;
        return 1+countChars(s.substring(1));
    }

    //task10
    static int gcd(int a, int b){
        if( b==0) return a;
        return gcd(b, a%b);
    }
}
