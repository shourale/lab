// Практическая работа №24. Задание 1.
// Реализовать абстрактную фабрику комплексных чисел с действительной и мнимой частями, а также
// конкретную фабрику.

package block_5.Practice24.Task_1;

public class ConcreteFactory implements ComplexAbstractFactory {
    @Override
    public Complex createComplex() {
        return new Complex();
    }

    @Override
    public Complex CreateComplex(int real, int image) {
        return new Complex(real, image);
    }
}

