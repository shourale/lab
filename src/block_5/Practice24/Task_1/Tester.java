package block_5.Practice24.Task_1;

public class Tester {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();
        System.out.println(factory.createComplex());
        System.out.println(factory.CreateComplex(3, 5));
        System.out.println(factory.CreateComplex(7, -2));
    }
}

