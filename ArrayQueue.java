package Practica1;

import java.util.Stack;

public class ArrayQueue<T> {
    private Object[] elements;
    private int front;
    private int rear;
    private int size;
    private int capacity;
    
    public ArrayQueue(int capacity) {
        this.capacity = capacity;
        this.elements = new Object[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }
    
    public void enqueue(T element) {
        if (size == capacity) {
            throw new IllegalStateException("Queue is full");
        }
        rear = (rear + 1) % capacity;
        elements[rear] = element;
        size++;
    }
    
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        T element = (T) elements[front];
        front = (front + 1) % capacity;
        size--;
        return element;
    }
    
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return (T) elements[front];
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public int size() {
        return size;
    }
    
    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        
        StringBuilder sb = new StringBuilder("[");
        int count = 0;
        int current = front;
        
        while (count < size) {
            sb.append(elements[current]);
            if (count < size - 1) {
                sb.append(", ");
            }
            current = (current + 1) % capacity;
            count++;
        }
        sb.append("]");
        return sb.toString();
    }
    
    // Método para invertir la cola usando un Stack auxiliar
    public ArrayQueue<T> reverse() {
        Stack<T> stack = new Stack<>();
        ArrayQueue<T> reversedQueue = new ArrayQueue<>(this.capacity);
        
        // Vaciar la cola original y llenar el stack
        while (!this.isEmpty()) {
            stack.push(this.dequeue());
        }
        
        // Vaciar el stack y llenar la nueva cola (invertida)
        while (!stack.isEmpty()) {
            reversedQueue.enqueue(stack.pop());
        }
        
        return reversedQueue;
    }
}