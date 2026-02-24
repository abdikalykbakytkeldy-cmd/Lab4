import java.util.Scanner;

public class Lab4ThreeExamples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Пример 1: Положительное, отрицательное или ноль
        System.out.print("Введите число: ");
        int n1 = sc.nextInt();
        if (n1 > 0) System.out.println("Положительное");
        else if (n1 < 0) System.out.println("Отрицательное");
        else System.out.println("Ноль");

        // Пример 2: Оценка студента по баллам
        System.out.print("Введите балл (0-100): ");
        int score = sc.nextInt();
        if (score >= 90) System.out.println("Оценка: 5");
        else if (score >= 75) System.out.println("Оценка: 4");
        else if (score >= 60) System.out.println("Оценка: 3");
        else System.out.println("Оценка: 2");

        // Пример 3: Сравнение двух чисел
        System.out.print("Введите два числа: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a > b) System.out.println(a + " больше " + b);
        else if (a < b) System.out.println(b + " больше " + a);
        else System.out.println("Числа равны");
    }
}