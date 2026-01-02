package com.neel.knowledge_hub.datastructure;

import java.util.LinkedList;
import java.util.List;

public class MyLinkedList<E> {

    private Node<E> head;
    private Node<E> tail;
    private int size = 0;

    public MyLinkedList(E element) {
        this.head = new Node(element);
    }

    public MyLinkedList() {
    }

    public void addHead(E element) {
        if (head == null) {
            head = new Node(element);
            tail = head;
            size++;
            return;
        }
        Node<E> node = new Node<>(element);
        node.next = head;
        head = node;
        size++;
    }

    
    public void addTail(E element) {
        if (tail == null) {
            addHead(element);
            return;
        }
        Node<E> node = new Node<>(element);
        tail.next = node;
        tail = node;
        size++;
    }

    public void add(int index, E element) {
        if(index == 0) {
            addHead(element);
            return;
        }
        int i=index-1;
        Node<E> currentNode = head;
        while(i>0 && currentNode != null) {
            currentNode = currentNode.next;
            i--;
        }
        Node<E> node = new Node<>(element);
        node.next = currentNode.next;
        currentNode.next = node;
        size++;
    }

    public void remove(E element) {
        if (head.element.equals(element)) {
            removeHead();
            return;
        }
        Node<E> prevNode = head;
        Node<E> currentNode = head.next;
        while (currentNode != null) {
            if (currentNode.element.equals(element)) {
                prevNode.next = currentNode.next;
                size--;
                break;
            }
            prevNode = currentNode;
            currentNode = currentNode.next;
        }
    }

    public void removeTail() {
        Node<E> currentNode = head;
        for(int i=0;i<size-2;i++) {
            currentNode = currentNode.next;
        }
        tail = currentNode;
        tail.next = null;
        size--;
    }

    public void removeHead() {
        head = head.next;
        if(head == null) tail = null;//In case where there is only 1 element and if its removed then both head and tail are null
        size--;
    }

    public void remove(int index) {
        if(index == 0) removeHead();
        if(index == size-1) removeTail();
        //complete this
        Node prev = get(index-1);
        prev.next = prev.next.next;
        size--;
    }

    public Node get(int index) {
        if(index == 0) return head;
        if(index == size-1) return tail;
        Node<E> currentNode = head;
        for(int i=1;i<=index;i++) {
            currentNode = currentNode.next;
        }
        System.out.println("Element at index: " + index + " is " + currentNode.element);
        return currentNode;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
   
    private class Node<E> {
        private E element;
        private Node<E> next;

        public Node(E element) {
            this.element = element;
        }
    }

    public void print() {
        Node<E> currentNode = head;
        while (currentNode != null) {
            System.out.print(currentNode.element + " -> ");
            currentNode = currentNode.next;
        }
        System.out.print("END");
        System.out.println("");
    }

    public static void main(String[] args) {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addHead("Hello");
        list.addHead("World");
        list.addHead("Wassup");
        list.add(0, "Helloooo");
        list.add(2, "Awesome");
        list.addTail("Bye");
        list.print();
        
        //Removing non existing element
        // System.out.println();
        // list.remove("something");
        // list.print();

        //Removing valid element
        System.out.println("Remove a valid element");
        list.remove("Hello");
        list.print();

        //Remove tail
        System.out.println("Remove tail");
        list.removeTail();
        list.print();

        //Get at particular index
        list.get(2);

        //Remove at particular index
        int indexToBeRemoved = 2;
        System.out.println("Before removing at index: " + indexToBeRemoved);
        list.print();
        list.remove(2);
        System.out.println("After removing at index: " + indexToBeRemoved);
        list.print();

        System.out.println("List size: " + list.size());
     }

}
