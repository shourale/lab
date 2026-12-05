// Практическая работа №24. Задание 1.
// Реализовать абстрактную фабрику комплексных чисел с действительной и мнимой частями, а также
// конкретную фабрику.

package block_5.Practice24.Task_1;

public class Tester {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();
        System.out.println(factory.createComplex());
        System.out.println(factory.CreateComplex(3, 5));
        System.out.println(factory.CreateComplex(7, -2));
    }
}

