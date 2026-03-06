// pq for the objects
import java.util.*;
public class pq1 {
    static class Student implements Comparable<Student> {
        // here comparable is an in built interface in java
        String name;
        int rank;
         public Student(String name, int rank) {
            this.name = name;
            this.rank = rank;
         }
         @Override
         public int compareTo(Student s2) {
            return this.rank - s2.rank;
         }
    }
public static void main(String args[]) {
    PriorityQueue<Student> pq = new PriorityQueue<>();
    pq.add(new Student("A", 4)); //o(logn)
        pq.add(new Student("B", 6));
        pq.add(new Student("C", 7));
        pq.add(new Student("D", 9));
    while(!pq.isEmpty()) {
        System.out.println(pq.peek().name + "->" + pq.peek().rank); //o(1)
        pq.remove(); //o(logn)
    }
}
}
