package Data;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class SinglyLinkedList<E> {
    private Node<E> head=null;
    private Node<E> tail=null;
    private int size=0;

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public void addFirst(E data){
        Node<E> newNode=new Node(data,head);
        head=newNode;
        if (tail == null){
            tail=newNode;
        }
        size++;
    }

    public void addLast(E data){
        Node<E> newNode=new Node(data,null);
        if(isEmpty())
            head=newNode;
        else
            tail.setNext(newNode);
        tail=newNode;
        size++;
    }

    public E removeFirst(){
        if (isEmpty()) return null;
        E delete = head.getData();
        head=head.getNext();
        size--;
        if(isEmpty()){
            tail=null;
        }
        return delete;
    }

    public E removeLast(){
        if (isEmpty())return null;
        E delete=tail.getData();
        if(head==tail){
            head=null;
            tail=null;
        } else {
            Node<E> temp=head;
            while (temp.getNext()!=tail){
                temp=temp.getNext();
            }
            temp.setNext(null);
            tail=temp;
        }
        size--;
        return delete;
    }

    // ====== الإضافات الجديدة ======

    public List<E> toList(){
        List<E> list=new ArrayList<>();
        Node<E> temp=head;
        while(temp!=null){
            list.add(temp.getData());
            temp=temp.getNext();
        }
        return list;
    }

    public boolean removeIf(Predicate<E> condition){
        if(isEmpty()) return false;

        if(condition.test(head.getData())){
            removeFirst();
            return true;
        }

        Node<E> current=head;
        while(current.getNext()!=null){
            if(condition.test(current.getNext().getData())){
                if(current.getNext()==tail){
                    tail=current;
                }
                current.setNext(current.getNext().getNext());
                size--;
                return true;
            }
            current=current.getNext();
        }
        return false;
    }

    public boolean updateIf(Predicate<E> condition,E newData){
        Node<E> temp=head;
        while(temp!=null){
            if(condition.test(temp.getData())){
                temp.setData(newData);
                return true;
            }
            temp=temp.getNext();
        }
        return false;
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