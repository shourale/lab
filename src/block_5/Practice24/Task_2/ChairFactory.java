// Практическая работа №24. Задание 2.
// Реализовать абстрактную фабрику стульев трех типов (викторианский, магический и функциональный)
// и клиентский класс для работы с ними.

package block_5.Practice24.Task_2;

public class ChairFactory implements AbstractChairFactory {
    @Override
    public VictorianChair createVictorianChair() {
        return new VictorianChair();
    }

    @Override
    public FunctionalChair createFunctionalChair() {
        return new FunctionalChair();
    }

    @Override
    public MagicChair createMagicChair() {
        return new MagicChair();
    }
}

