// Практическая работа №23. Задание 2.
// Создать интерфейс Queue и абстрактный класс AbstractQueue для общей логики очередей.
// Реализовать ArrayQueue на массиве и LinkedQueue на связном списке, проверить их работу.

package block_5.Practice23.Task_2;

public class LinkedQueue extends AbstractQueue {
    private Node head=null;
    private Node tail=null;
    @Override
    protected void enqueueImpl(int element){
        Node node = new Node(element);
        if (head==null) {
            head=tail=node;
        }
        else{
            tail.next=node;
            tail=tail.next;
        }
    }
    @Override
    protected int dequeueImpl(){
        Node element=head;
        head=head.next;
        if (head == null) {
            tail = null;}
        return element.data;

    }
    @Override
    protected int elementImpl(){
        return head.data;
    }
    @Override
    protected void clearImpl(){
        head=tail=null;
    }
}
