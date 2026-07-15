package org.example;

public class Main {
    public static void main(String[] args) {

        // Объявляем переменную для стоимости билета
        int ticketPrice = 13676;

        // 2. Объявляем переменную для хранения количества рублей для одной бонусной мили
        int rublesPerMile = 20;

        // 3. Рассчитываем количество бонусныъ миль
        int bonusMiles = ticketPrice / rublesPerMile;

        //4. Выводим результат на экран
        System.out.println("Количество начисленных миль: " + bonusMiles);
    }
}