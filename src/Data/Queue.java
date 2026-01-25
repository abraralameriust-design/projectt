package Data;

import java.util.List;
import java.util.function.Predicate;

public interface Queue<E> {

    // الأساسيات
    boolean isEmpty();
    int size();
    void enqueue(E data);
    E dequeue();
    E front();

    // دوال عملية للاستخدام داخل المشروع
    List<E> toList();
    boolean removeIf(Predicate<E> condition);
    boolean updateIf(Predicate<E> condition, E newData);
}