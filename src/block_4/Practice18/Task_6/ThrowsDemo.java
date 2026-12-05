// Практическая работа №18. Задание 6.
// Передать исключение из getDetails в вызывающий метод printMessage и обработать его там.

package block_4.Practice18.Task_6;

public class ThrowsDemo {
    public void printMessage(String key) {
        try{
            String message = getDetails(key);
            System.out.println( message );
        }
        catch (NullPointerException e){
            System.out.println(e.getMessage());
        }

    }
    public String getDetails(String key) {
        if(key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key; }
    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        demo.printMessage("abc");
        demo.printMessage(null);
    }
}
