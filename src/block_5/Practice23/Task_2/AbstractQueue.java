// Практическая работа №23. Задание 2.
// Создать интерфейс Queue и абстрактный класс AbstractQueue для общей логики очередей.
// Реализовать ArrayQueue на массиве и LinkedQueue на связном списке, проверить их работу.

package block_5.Practice23.Task_2;

public abstract class AbstractQueue implements Queue {
    private int size;
    @Override
    public int size() {
        return size;
    }
    @Override
    public boolean isEmpty() {
        return size == 0;

    }
    @Override
    public void enqueue(int x){
        enqueueImpl(x);
        size++;
    }
    protected abstract void enqueueImpl(int x);
    @Override
    public int dequeue(){
        if (isEmpty()){
            throw new IllegalStateException("Очередь пустая");
        }
        int element= dequeueImpl();
        size--;
        return element;
    }
    protected abstract int dequeueImpl();
    @Override
    public int element(){
        if (size==0){
            throw new IllegalStateException("Очередь пустая");
        }
        return elementImpl();
    }
    protected abstract int elementImpl();
    @Override
    public void clear(){

        clearImpl();
        size=0;
    }
    protected abstract void clearImpl();

}
