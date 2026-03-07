// import java.util.*;


// public class nearby_cars {
//     static class point implements Comparable<point> {
//         int X;
//         int Y;
//         int distsq;
//         public point(int X, int Y,int distsq) {
//             this.X = X;
//             this.Y = Y;
//             this.distsq = distsq;
//         }
//         @Override 
//         public int compareTo(point p2) {
//             return this.distsq - p2.distsq;
//         }
//     }
//     public static void main(String[] args) {
//         int pts[][] = {{3,3},{5,-1},{-2,4}};
//         int k = 2;
//         PriorityQueue <point> pq = new PriorityQueue<>();
//         for(int i=0; i<pts.length; i++) {
//             int distsq = pts[i][0] * pts[i][0] + pts[i][1]*pts[i][1]; // x^2+Y^2
//             pq.add(new point(pts[i][0],pts[i][1],distsq));
//         }
//         for(int i=0; i<k; i++) {
//             System.out.println("c" + pq.remove());
//         }
//     }
    
// }


import java.util.*;

public class nearby_cars {
    static class point implements Comparable<point> {
        int X;
        int Y;
        int distsq;

        public point(int X, int Y, int distsq) {
            this.X = X;
            this.Y = Y;
            this.distsq = distsq;
        }

        @Override
        public int compareTo(point p2) {
            return this.distsq - p2.distsq;
        }
    }

    public static void main(String[] args) {

        int pts[][] = {{3,3},{5,-1},{-2,4}};
        int k = 2;

        PriorityQueue<point> pq = new PriorityQueue<>();

        for(int i=0; i<pts.length; i++) {
            int distsq = pts[i][0]*pts[i][0] + pts[i][1]*pts[i][1];
            pq.add(new point(pts[i][0], pts[i][1], distsq));
        }

        for(int i=0; i<k; i++) {
            point p = pq.remove();
            System.out.println("Car at (" + p.X + "," + p.Y + ")");
        }
    }
}