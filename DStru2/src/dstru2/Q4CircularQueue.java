//package dstru2;


public  static class Q4CircularQueue {
  int[] q;
    int front = 0, rear = 0, size = 0;

   Q4CircularQueue (int n) {
        q = new int[n];
    }

    void enqueue(int x) {
        if (size == q.length) { 
        System.out.println("Full");
        return; 
        }
        q[rear] = x;
        rear = (rear + 1) % q.length;
        size++;
        display();
    }

    void dequeue() {
        if (size == 0) {
         System.out.println("Empty"); return; }
        front = (front +1);
        size--;
        display();
    }
    void display() {
        System.out.print("Queue: ");
        for (int i = 0; i < size; i++) {
System.out.print(q[(front + i) % q.length] + " ");
        }
        System.out.println();
    }
    
}
public static void main(String[] args) {
        Q4CircularQueue c = new Q4CircularQueue(5);

        c.enqueue(10);
        c.enqueue(20);
        c.enqueue(30);
        c.enqueue(50);
        c.dequeue();
        c.enqueue(40);
        c.enqueue(60);
        c.dequeue();
    }
