import java.util.Iterator;
import java.util.LinkedList;

public class Stack<E> implements Iterable<E>{

    private LinkedList<E> list;

    Stack(){
        this.list = new LinkedList<>();//выделение памяти через конструктор
    }
    // push кладет переданный объект на верх стека(стопки)
    public void push(E elem){
        list.add(elem);
    }
    // pop возвращает верхний объект стека(стопки)
    public E pop(){
        if(list.isEmpty()){
            return null;
        }
        E value = list.getLast();
        list.remove(list.size() - 1);
        return value;
    }
    public boolean isEmpty(){
        return list.isEmpty();
    }
    public int size(){
        return list.size();
    }

    public Iterator<E> iterator() {
        return new Iter<E>(list);
    }

    private static class Iter<E> implements Iterator<E> {

        private int ref;

        private LinkedList<E> list;
        Iter(LinkedList<E> list){
            this.list = list;
            this.ref = list.size();
        }

        public boolean hasNext() {
            return ref != 0;//true
        }


        public E next() {
            ref--;
            return list.get(ref);
        }
    }
}
