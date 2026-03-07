import java.util.*;

// in priority queue the numbers should be stored as well as their index

public class SlidingWindow { //o(nlogk)

    static class Pair implements Comparable<Pair> {
        int val;
        int idx;

        public Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }

        @Override
        public int compareTo(Pair p2) {

            // ascending
            // return this.val - p2.val;

            // descending
            return p2.val - this.val;
        }
    }  // ✅ Pair class closed here

    public static void main(String args[]) {

        int arr[] = {1,3,-1,-3,5,3,6,7};
        int k = 3;

        int res[] = new int[arr.length - k + 1];

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        // 1st window
        for (int i = 0; i < k; i++) {
            pq.add(new Pair(arr[i], i));
        }

        res[0] = pq.peek().val;

        for (int i = k; i < arr.length; i++) {

            while (pq.size() > 0 && pq.peek().idx <= (i - k)) {
                pq.remove();
            }

            pq.add(new Pair(arr[i], i));

            res[i - k + 1] = pq.peek().val;
        }

        // print result
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }

        System.out.println();
    }
}


// Where compareTo() is used in your code

// In your code, the method is used mainly during:

// pq.add(new Pair(arr[i], i));

// Every time you add an element, the PriorityQueue compares it with existing elements to place it in the correct position.

// During this comparison, Java calls:

// compareTo()