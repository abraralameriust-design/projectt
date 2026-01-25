package Data;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class CircularLinkedList<E> {
    private Node<E> tail;
    private int size;

    public CircularLinkedList(){
        tail=null;
        size=0;
    }

    public void addFirst(E data){
        if(tail==null){
            tail=new Node<>(data,null);
            tail.setNext(tail);
        } else {
            Node<E> newNode=new Node<>(data,tail.getNext());
            tail.setNext(newNode);
        }
        size++;
    }

    public void addLast(E data){
        addFirst(data);
        tail=tail.getNext();
    }

    public E removeFirst(){
        if(tail==null) return null;
        E delete=tail.getNext().getData();
        if(tail==tail.getNext()){
            tail=null;
        } else {
            tail.setNext(tail.getNext().getNext());
        }
        size--;
        return delete;
    }

    // ====== الإضافات الجديدة ======

    public List<E> toList(){
        List<E> list=new ArrayList<>();
        if(tail==null) return list;

        Node<E> temp=tail.getNext();
        do{
            list.add(temp.getData());
            temp=temp.getNext();
        } while(temp!=tail.getNext());

        return list;
    }

    public boolean removeIf(Predicate<E> condition){
        if(tail==null) return false;

        Node<E> current=tail;
        do{
            Node<E> next=current.getNext();
            if(condition.test(next.getData())){
                if(next==tail){
                    removeLast();
                } else {
                    current.setNext(next.getNext());
                    size--;
                }
                return true;
            }
            current=current.getNext();
        } while(current!=tail);

        return false;
    }

    public boolean updateIf(Predicate<E> condition,E newData){
        if(tail==null) return false;

        Node<E> temp=tail.getNext();
        do{
            if(condition.test(temp.getData())){
                temp.setData(newData);
                return true;
            }
            temp=temp.getNext();
        } while(temp!=tail.getNext());

        return false;
    }

    public E removeLast(){
        if(tail==null) return null;
        E delete=tail.getData();
        if(tail==tail.getNext()){
            tail=null;
        } else {
            Node<E> temp=tail.getNext();
            while(temp.getNext()!=tail){
                temp=temp.getNext();
            }
            temp.setNext(tail.getNext());
            tail=temp;
        }
        size--;
        return delete;
    }

    class Node<E>{
        private E data;
        private Node<E> next;

        public Node(E data,Node<E> next){
            this.data=data;
            this.next=next;
        }

        public E getData(){ return data; }
        public void setData(E data){ this.data=data; }
        public Node<E> getNext(){ return next; }
        public void setNext(Node<E> next){ this.next=next; }
    }
}