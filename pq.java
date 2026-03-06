import java.util.*;
public class pq {
    public static void main(String args[]) {
       PriorityQueue<Integer> pq = new PriorityQueue<>();
        // PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        // this will means the comparartor will reverse the order like reverse the order
        //comparator is like interfaces
        pq.add(3);
        pq.add(4);
        pq.add(1);
         while(!pq.isEmpty()) {
            System.out.println(pq.peek());
            pq.remove();
         }
    }
}