// Практическая работа №20. Задание 5.
// Реализовать обобщенный класс числовой матрицы с операциями сложения, вычитания и умножения и
// проверкой размеров.

package block_4.Practice20.Task_5;

import java.util.Arrays;

public class Matrix<T extends Number> {
    private final T[][] values;
    private final int rows;
    private final int columns;

    public Matrix(T[][] values) {
        if (values.length == 0 || values[0].length == 0) {
            throw new IllegalArgumentException("Матрица пуста");
        }
        rows = values.length;
        columns = values[0].length;
        this.values = values.clone();
        for (int row = 0; row < rows; row++) {
            if (values[row].length != columns) {
                throw new IllegalArgumentException("Строки матрицы разной длины");
            }
            this.values[row] = values[row].clone();
        }
    }

    public Matrix<Double> add(Matrix<? extends Number> other) {
        checkSameSize(other);
        Double[][] result = new Double[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                result[row][col] = values[row][col].doubleValue() + other.values[row][col].doubleValue();
            }
        }
        return new Matrix<>(result);
    }

    public Matrix<Double> subtract(Matrix<? extends Number> other) {
        checkSameSize(other);
        Double[][] result = new Double[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                result[row][col] = values[row][col].doubleValue() - other.values[row][col].doubleValue();
            }
        }
        return new Matrix<>(result);
    }

    public Matrix<Double> multiply(Matrix<? extends Number> other) {
        if (columns != other.rows) {
            throw new IllegalArgumentException("Размеры матриц не подходят для умножения");
        }
        Double[][] result = new Double[rows][other.columns];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < other.columns; col++) {
                double sum = 0;
                for (int k = 0; k < columns; k++) {
                    sum += values[row][k].doubleValue() * other.values[k][col].doubleValue();
                }
                result[row][col] = sum;
            }
        }
        return new Matrix<>(result);
    }

    private void checkSameSize(Matrix<? extends Number> other) {
        if (rows != other.rows || columns != other.columns) {
            throw new IllegalArgumentException("Размеры матриц должны совпадать");
        }
    }

    @Override
    public String toString() {
        return Arrays.deepToString(values);
    }

    public static void main(String[] args) {
        Matrix<Integer> first = new Matrix<>(new Integer[][]{{1, 2}, {3, 4}});
        Matrix<Double> second = new Matrix<>(new Double[][]{{2.0, 0.5}, {1.0, 2.0}});
        System.out.println(first.add(second));
        System.out.println(first.subtract(second));
        System.out.println(first.multiply(second));
    }
}
