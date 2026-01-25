package Data;

import java.util.List;
import java.util.function.Predicate;

public class SLinkedQueue<E> implements Queue<E> {

    private SinglyLinkedList<E> slist = new SinglyLinkedList<>();

    // ===== أساسيات Queue =====

    @Override
    public boolean isEmpty() {
        return slist.isEmpty();
    }

    @Override
    public int size() {
        return slist.size();
    }

    @Override
    public void enqueue(E data) {
        slist.addLast(data);
    }

    @Override
    public E dequeue() {
        return slist.removeFirst();
    }

    @Override
    public E front() {
        if (slist.isEmpty()) return null;
        return slist.toList().get(0); // لأن getFirst غير موجودة
    }

    // ===== الدوال العملية =====

    @Override
    public List<E> toList() {
        return slist.toList();
    }

    @Override
    public boolean removeIf(Predicate<E> condition) {
        return slist.removeIf(condition);
    }

    @Override
    public boolean updateIf(Predicate<E> condition, E newData) {
        return slist.updateIf(condition, newData);
    }

    // اختياري للطباعة السريعة
    public void display() {
        for (E e : slist.toList()) {
            System.out.println(e);
        }
    }
}