import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static boolean isEven(int n) {
        if (n % 2 == 0) return true;

        return false;
    }

    public static int max3(int a, int b, int c) {
        int max1 = Math.max(a, Math.max(b, c));

        return max1;
    }

    public static int abs(int x) {

        return Math.abs(x);
    }

    public static double abs(double x) {
        double absX = Math.abs(x);

        return absX;
    }

    public static int safeDivide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("error второе число должно быть > 0");
        }

        return a / b;
    }

    public static int sum(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array is null");
        }

        int sum = 0;
        for (int i : arr) {
            sum += i;
        }

        return sum;
    }

    public static int countPositive(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array is null");
        }

        int countPositive = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) countPositive++;
        }

        return countPositive;
    }

    public static long sum(long... nums) {
        long sum = 0;
        for (long i : nums) {
            sum += i;
        }

        return sum;

    }

    public static boolean isNumericPalindrome(int n) {
        int beginNumber = n;
        int lastNumber = 0;
        while (n > 0) {
            lastNumber = lastNumber * 10 + n % 10;
            n /= 10;
        }

        if (beginNumber == lastNumber) {
            return true;
        }

        return false;
    }
    public static String reverse(String s){
        StringBuilder sb = new StringBuilder();
        sb.append(s).reverse();

        return sb.toString();
    }
    public static int countWords(String s){
        String [] res = s.trim().split("\\s+");
        int countWords = 0;
        for (String i : res) countWords ++;

        return countWords;
    }
    public static String squeezeSpaces(String s){
        String resS = s.replaceAll("\\s+", " ").trim();

        return resS;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*
        int n = sc.nextInt();
        boolean isEven = isEven(n);
        System.out.println(isEven);*/

        /*int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int max3= max3(a, b, c);
        System.out.println(max3);*/

       /* int x = sc.nextInt();
        double x1 = sc.nextDouble();
        int intAbsX = abs(x);
        double doubleAbsX = abs(x1);
        System.out.println(intAbsX + " " + doubleAbsX);*/

       /* int a = sc.nextInt();
        int b = sc.nextInt();
        int divide = safeDivide(a, b);
        System.out.println(divide);*/

        /*int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int sumArr = sum(arr);
        System.out.println(sumArr);*/

        /*int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int countPositiveArr = countPositive(arr);
        System.out.println(countPositiveArr);*/

        /*int n = sc.nextInt();
        long[] arr = new long[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextLong();
        }

        long sumLong = sum(arr);
        System.out.println(sumLong);*/

        /*int n = sc.nextInt();
        boolean isNumericPalindrome = isNumericPalindrome(n);
        System.out.println(isNumericPalindrome);*

         */
        String s = sc.nextLine();
        //System.out.println(reverse(s));
        //System.out.println(countWords(s));
        //System.out.println(squeezeSpaces(s));


    }
}