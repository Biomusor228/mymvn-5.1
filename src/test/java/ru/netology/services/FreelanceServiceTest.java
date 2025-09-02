package ru.netology.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class FreelanceServiceTest {

    @Test
    public void testCalculateExample1() {
        FreelanceService service = new FreelanceService();
        long income = 10_000L;
        long expenses = 3_000L;
        long threshold = 20_000L;

        int expected = 3;
        int actual = service.calculate(income, expenses, threshold);

        System.out.println("Первая задача:");
        System.out.println("ЗП: " + income + ", Ежемесячные траты: " + expenses + ", Порог: " + threshold);
        System.out.println("Ожидаемое количество месяцев отдыха: " + expected + ", фактически: " + actual);
        System.out.println("-----------------------------------------------------");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testCalculateExample2() {
        FreelanceService service = new FreelanceService();
        long income = 100_000L;
        long expenses = 60_000L;
        long threshold = 150_000L;

        int expected = 2;
        int actual = service.calculate(income, expenses, threshold);

        System.out.println("Вторая задача:");
        System.out.println("ЗП: " + income + ", Ежемесячные траты: " + expenses + ", Порог: " + threshold);
        System.out.println("Ожидаемое количество месяцев отдыха: " + expected + ", фактически: " + actual);
        System.out.println("-----------------------------------------------------");

        Assertions.assertEquals(expected, actual);
    }

        @Test
        public void testCalculateExample3() {
            FreelanceService service = new FreelanceService();
            long income = 100_000L;
            long expenses = 3_000L;
            long threshold = 20_000L;

            int expected = 8;
            int actual = service.calculate(income, expenses, threshold);

            System.out.println("Третья задача:");
            System.out.println("ЗП: " + income + ", Ежемесячные траты: " + expenses + ", Порог: " + threshold);
            System.out.println("Ожидаемое количество месяцев отдыха: " + expected + ", фактически: " + actual);
            System.out.println("-----------------------------------------------------");

            Assertions.assertEquals(expected, actual);
        }

        @Test
        public void testCalculateExample4() {
            FreelanceService service = new FreelanceService();
            long income = 23_000L;
            long expenses = 3_000L;
            long threshold = 20_000L;

            int expected = 6;
            int actual = service.calculate(income, expenses, threshold);

            System.out.println("Четвёртая задача:");
            System.out.println("ЗП: " + income + ", Ежемесячные траты: " + expenses + ", Порог: " + threshold);
            System.out.println("Ожидаемое количество месяцев отдыха: " + expected + ", фактически: " + actual);
            System.out.println("-----------------------------------------------------");

            Assertions.assertEquals(expected, actual);
        }

        @Test
        public void testCalculateExample5() {
            FreelanceService service = new FreelanceService();
            long income = 3_000L;
            long expenses = 3_000L;
            long threshold = 20_000L;

            int expected = 0;
            int actual = service.calculate(income, expenses, threshold);

            System.out.println("Пятая задача:");
            System.out.println("ЗП: " + income + ", Ежемесячные траты: " + expenses + ", Порог: " + threshold);
            System.out.println("Ожидаемое количество месяцев отдыха: " + expected + ", фактически: " + actual);
            System.out.println("-----------------------------------------------------");

            Assertions.assertEquals(expected, actual);
        }

        @Test
        public void testCalculateExample6() {
            FreelanceService service = new FreelanceService();
            long income = 10_000L;
            long expenses = 3_000L;
            long threshold = 20_000L;

            int expected = 3;
            int actual = service.calculate(income, expenses, threshold);

            System.out.println("Шестая задача:");
            System.out.println("ЗП: " + income + ", Ежемесячные траты: " + expenses + ", Порог: " + threshold);
            System.out.println("Ожидаемое количество месяцев отдыха: " + expected + ", фактически: " + actual);
            System.out.println("-----------------------------------------------------");

            Assertions.assertEquals(expected, actual);
        }
    @Test
    public void testCalculateExample7() {
        FreelanceService service = new FreelanceService();
        long income = 1_000_000;
        long expenses = 3_000;
        long threshold = 20_000L;

        int expected = 9;
        int actual = service.calculate(income, expenses, threshold);

        System.out.println("Седьмая задача:");
        System.out.println("ЗП: " + income + ", Ежемесячные траты: " + expenses + ", Порог: " + threshold);
        System.out.println("Ожидаемое количество месяцев отдыха: " + expected + ", фактически: " + actual);
        System.out.println("-----------------------------------------------------");

        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void testCalculateExample8() {
        FreelanceService service = new FreelanceService();
        int income = 10_000_000;
        int expenses = 3_000;
        int threshold = 20_000;

        int expected = 10;
        int actual = service.calculate(income, expenses, threshold);

        System.out.println("Восьмая задача:");
        System.out.println("ЗП: " + income + ", Ежемесячные траты: " + expenses + ", Порог: " + threshold);
        System.out.println("Ожидаемое количество месяцев отдыха: " + expected + ", фактически: " + actual);
        System.out.println("-----------------------------------------------------");

        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void testCalculateExampl9() {
        FreelanceService service = new FreelanceService();
        long income = 100_000_000_000L;
        long expenses = 3_000L;
        long threshold = 20_000L;

        int expected = 11;
        int actual = service.calculate(income, expenses, threshold);

        System.out.println("Девятая задача:");
        System.out.println("ЗП: " + income + ", Ежемесячные траты: " + expenses + ", Порог: " + threshold);
        System.out.println("Ожидаемое количество месяцев отдыха: " + expected + ", фактически: " + actual);
        System.out.println("-----------------------------------------------------");

        Assertions.assertEquals(expected, actual);
    }
    }

