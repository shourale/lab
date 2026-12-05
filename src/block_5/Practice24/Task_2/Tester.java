// Практическая работа №24. Задание 2.
// Реализовать абстрактную фабрику стульев трех типов (викторианский, магический и функциональный)
// и клиентский класс для работы с ними.

package block_5.Practice24.Task_2;

public class Tester {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();

        client.Sit(factory.createVictorianChair());
        client.Sit(factory.createFunctionalChair());
        client.Sit(factory.createMagicChair());
    }
}

