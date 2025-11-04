package Practica1;

public class Main {
    public static void main(String[] args) {
       
        ArrayQueue<Customer> customerQueue = new ArrayQueue<>(10);
        
        
      
        customerQueue.enqueue(new Customer(1, "Ana"));
        customerQueue.enqueue(new Customer(2, "Luis"));
        customerQueue.enqueue(new Customer(3, "Maya"));
        customerQueue.enqueue(new Customer(4, "Carlos"));
        customerQueue.enqueue(new Customer(5, "Sofia"));
        customerQueue.enqueue(new Customer(6, "Pedro"));
        
        
        System.out.println("Antes de invertir:");
        System.out.println(customerQueue);
        System.out.println("Elementos antes = " + customerQueue.size());
        
        
        ArrayQueue<Customer> reversedQueue = customerQueue.reverse();
      
        System.out.println("\nDespués de invertir:");
        System.out.println(reversedQueue);
        System.out.println("Elementos después = " + reversedQueue.size());
    }
}