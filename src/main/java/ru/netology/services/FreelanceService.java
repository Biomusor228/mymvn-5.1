package ru.netology.services;

public class FreelanceService {
    public int calculate(long income, long expenses, long threshold) {
        long money = 0; // изначально денег нет
        int count = 0; // месяцев отдыха в итоге

        for (int month = 0; month < 12; month++) {
            if (money >= threshold) {
                // если отдыхаем, то к обязательным тратам прибавляются траты на отдых, уменьшающие капитал в три раза
                money = (money - expenses) / 3;
                count++;
            } else { // иначе мы работаем, к скопленному капиталу с прошлых месяцев прибавляем зп и вычитаем ежемесячные траты
                money = money + income - expenses;
            }
        }
        return count;
    }
}
