// Практическая работа №24. Задание 1.
// Реализовать абстрактную фабрику комплексных чисел с действительной и мнимой частями, а также
// конкретную фабрику.

package block_5.Practice24.Task_1;

public class Complex {
    private final int real;
    private final int image;

    public Complex() {
        this(0, 0);
    }

    public Complex(int real, int image) {
        this.real = real;
        this.image = image;
    }

    public int getReal() {
        return real;
    }

    public int getImage() {
        return image;
    }

    @Override
    public String toString() {
        return real + (image < 0 ? " - " + Math.abs((long) image) : " + " + image) + "i";
    }
}

