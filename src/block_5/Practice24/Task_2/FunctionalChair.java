// Практическая работа №24. Задание 2.
// Реализовать абстрактную фабрику стульев трех типов (викторианский, магический и функциональный)
// и клиентский класс для работы с ними.

package block_5.Practice24.Task_2;

public class FunctionalChair implements Chair {
    @Override
    public void sit() {
        System.out.println("Сели на многофункциональный стул");
    }
}

