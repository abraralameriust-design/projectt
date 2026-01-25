package Data;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class DoublyLinkedList<E> {
    private Node<E> header;
    private Node<E> tailer;
    private int size=0;

    public DoublyLinkedList() {
        header=new Node<>(null,null,null);
        tailer=new Node<>(header,null,null);
        header.setNext(tailer);
    }

    private void addBetween(Node<E> left,E data,Node<E> right){
        Node<E> newNode=new Node<>(left,data,right);
        left.setNext(newNode);
        right.setPrev(newNode);
        size++;
    }

    public void addFirst(E data){
        addBetween(header,data,header.getNext());
    }

    public void addLast(E data){
        addBetween(tailer.getPrev(),data,tailer);
    }

    public E removeFirst(){
        if(size==0) return null;
        return remove(header.getNext());
    }

    public E removeLast(){
        if(size==0) return null;
        return remove(tailer.getPrev());
    }

    private E remove(Node<E> node){
        Node<E> left=node.getPrev();
        Node<E> right=node.getNext();
        left.setNext(right);
        right.setPrev(left);
        size--;
        return node.getData();
    }

    // ====== الإضافات الجديدة ======

    public List<E> toList(){
        List<E> list=new ArrayList<>();
        Node<E> temp=header.getNext();
        while(temp!=tailer){
            list.add(temp.getData());
            temp=temp.getNext();
        }
        return list;
    }

    public boolean removeIf(Predicate<E> condition){
        Node<E> temp=header.getNext();
        while(temp!=tailer){
            if(condition.test(temp.getData())){
                remove(temp);
                return true;
            }
            temp=temp.getNext();
        }
        return false;
    }

    public boolean updateIf(Predicate<E> condition,E newData){
        Node<E> temp=header.getNext();
        while(temp!=tailer){
            if(condition.test(temp.getData())){
                temp.setData(newData);
                return true;
            }
            temp=temp.getNext();
        }
        return false;
    }

    class Node<E>{
        private Node<E> prev;
        private E data;
        private Node<E> next;

        public Node(Node<E> prev,E data,Node<E> next){
            this.prev=prev;
            this.data=data;
            this.next=next;
        }

        public Node<E> getPrev(){ return prev; }
        public void setPrev(Node<E> prev){ this.prev=prev; }
        public E getData(){ return data; }
        public void setData(E data){ this.data=data; }
        public Node<E> getNext(){ return next; }
        public void setNext(Node<E> next){ this.next=next; }
    }
}