public class Main {
    public static void main(String[] args) {
        //HomeWork7Cycles1-2-2
        System.out.println("HomeWork7Cycles1-2");
        //task1
        System.out.println("Task 1");
        int i = 1;
        int sum = 0;
        int salary = 15_000;
        int totalMoney = 2_459_000;
        while (sum <= totalMoney) {
            sum += salary;
            System.out.println("Месяц " + i++ + ", сумма накоплений равна " + sum + " рублей");
        }

        //task2
        System.out.println("Task 2");
        i = 1;
        while (i <= 10) {
            System.out.print(i++ + " ");
        }
        System.out.println();
        for (i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        //task3
        System.out.println("Task 3");
        int population = 12000000; //начальная численность
        int birth = 17; // рождаемость на 1000чел
        int death = 8; // смертность на 1000чел
        int years = 10; // кол-во лет
        int fyear = 1; // текущий год
        while (fyear <= years) {
            population += population/1000 * (birth - death);
            System.out.println("Год " + fyear++ + ", численность населения составляет " + population);
        }

        //task4
        System.out.println("Task 4");
        int month = 1; // счетчик месяцев
        long currentAmount = 15000L;  // текущая сумма вклада
        long finAmount = 12000000L; // нужная сумма
        while (currentAmount < finAmount) {
            currentAmount = (long) (currentAmount * 1.07);
            System.out.println("Месяц " + month++ + ", сумма накоплений равна " + currentAmount + " рублей");
        }

        //task5
        System.out.println("Task 5");
        currentAmount = 15000L;
        month = 0;
        while (currentAmount <= finAmount) {
            currentAmount = (int) (currentAmount * 1.07);
            month++;
            if (month % 6 == 0) {
                System.out.println("Месяц " + month + ", сумма накопления равна " + currentAmount);
            }
        }
        //task6
        System.out.println("Task 6");
        currentAmount = 15000L;
        month = 0;
        int term = 108;
        while (month <= term) {
            currentAmount = (long) (currentAmount * 1.07);
            month++;
            if (month % 6 == 0) {
                System.out.println("Месяц " + month + ", сумма накопления равна " + currentAmount);
            }
        }
        //task7
        System.out.println("Task 7");
        int friday = 5;
        int quantity = 31;
        do {
            System.out.println("Сегодня пятница, " + friday + "-е число. Необходимо подготовить отчет");
            friday += 7;
        }
        while (friday < quantity);

        //task8
        System.out.println("Task 8");
        int year = 2024;
        int start = year - 200;
        int stop = year + 100;
        for (i = start; i <= stop; i++) {
            if (i % 79 == 0) {
                System.out.println(i);
            }
        }
    }
}
