package pack_1;

import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    public static int factorial(int num) {
        if (num < 0) {
            System.out.println("Введённое число меньше 0");
            return 0;
        }
        int res = 1;
        for (int i = 1; i <= num; i++) {
            res *= i;
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 1, 2, 3, 5, 8, 13, 21, 33, 54};
        float kol = 10;
        float count = 0;
        float mean_arr;
        System.out.print("Массив: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(arr[i] + " ");
            count += arr[i];
        }
        mean_arr = count / kol;
        System.out.println("\nСумма элементов целочисленного массива: " + count + "\nСреднее арифметическое элементов: " + mean_arr);

        double ch = 0;
        int[] arr1 = new int[10];
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Массив: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(arr[i] + " ");
            count += arr[i];
        }
        int gran = 0;
        count = 0;
        while (gran <= 9) {
            count += arr[gran];
            gran += 1;
        }
        System.out.println(count);

        gran = 0;
        count = 0;
         do {
            count += arr[gran];
            gran += 1;
        } while (gran <= 9);
        System.out.println(count + " ");

        if (args.length == 0) {
            System.out.println("\nАргументы командной строки отсутствуют\n");
        } else {
            System.out.println("Аргументы командной строки: ");
            for (int i = 0; i < args.length; i++) {
                System.out.print(args[i] + " ");
            }
        }

        System.out.print("\n\n");
        double val = 0;
        DecimalFormat myFormat = new DecimalFormat("#.###");
        for (int i = 1; i <= 10; i++) {
            val += 1.0/i;
            System.out.println(i + " номер гармонического ряда = " + myFormat.format(val));
        }

        int num = 0;
        System.out.print("\nВведите число, факториал которого нужно найти: ");
        num = sc.nextInt();
        System.out.println("Получившееся значение: " + factorial(num));
    }
}