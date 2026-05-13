public class Main {
    public static void main(String[] args) {
        // Задача 1: числа от 1 до 10
        System.out.println("Задача 1:");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println(); // перевод строки

        // Задача 2: числа от 10 до 1
        System.out.println("\nЗадача 2:");
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println(); // перевод строки

        // Задача 3: чётные числа от 0 до 17
        System.out.println("\nЗадача 3:");
        for (int i = 0; i <= 17; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println(); // перевод строки

        // Задача 4: числа от 10 до −10
        System.out.println("\nЗадача 4:");
        for (int i = 10; i >= -10; i--) {
            System.out.print(i + " ");
        }
        System.out.println(); // перевод строки

        // Задача 5: високосные года с 1904 по 2096
        System.out.println("\nЗадача 5:");
        for (int year = 1904; year <= 2096; year += 4) {
            // Проверка на високосный год: делится на 4, но не на 100, или делится на 400
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println(year + " год является високосным");
            }
        }

        // Задача 6: последовательность 7, 14, 21, ..., 98
        System.out.println("\nЗадача 6:");
        for (int i = 7; i <= 98; i += 7) {
            System.out.print(i + " ");
        }
        System.out.println(); // перевод строки

        // Задача 7: последовательность 1, 2, 4, 8, ..., 512
        System.out.println("\nЗадача 7:");
        for (int i = 1; i <= 512; i *= 2) {
            System.out.print(i + " ");
        }
        System.out.println(); // перевод строки

        // Задача 8: накопления «в банку» (29 000 руб./мес)
        System.out.println("\nЗадача 8:");
        int monthlyDeposit = 29000;
        int totalSavings = 0;
        for (int month = 1; month <= 12; month++) {
            totalSavings += monthlyDeposit;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + totalSavings + " рублей");
        }

        // Задача 9: накопления в банке под 12 % годовых
        System.out.println("\nЗадача 9:");
        double annualInterestRate = 0.12;
        double monthlyInterestRate = annualInterestRate / 12; // месячная ставка
        double bankSavings = 0;
        for (int month = 1; month <= 12; month++) {
            bankSavings += monthlyDeposit; // добавляем ежемесячный взнос
            bankSavings += bankSavings * monthlyInterestRate; // начисляем проценты
            System.out.println("Месяц " + month + ", сумма накоплений равна " + (int) bankSavings + " рублей");
        }

        // Задача 10: таблица умножения на 2
        System.out.println("\nЗадача 10:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("2*" + i + "=" + (2 * i));
        }
    }
}
