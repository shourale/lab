// Практическая работа №24. Задание 1.
// Реализовать абстрактную фабрику комплексных чисел с действительной и мнимой частями, а также
// конкретную фабрику.

package block_5.Practice24.Task_1;

public interface ComplexAbstractFactory {
    Complex createComplex();
    Complex CreateComplex(int real, int image);
}

