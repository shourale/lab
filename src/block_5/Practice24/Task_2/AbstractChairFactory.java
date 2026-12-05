// Практическая работа №24. Задание 2.
// Реализовать абстрактную фабрику стульев трех типов (викторианский, магический и функциональный)
// и клиентский класс для работы с ними.

package block_5.Practice24.Task_2;

public interface AbstractChairFactory {
    VictorianChair createVictorianChair();
    FunctionalChair createFunctionalChair();
    MagicChair createMagicChair();
}

