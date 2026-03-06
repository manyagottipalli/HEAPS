
import java.util.*;

public class HEP {
    static class heap {
        ArrayList<Integer> arr = new ArrayList<>();
        public void add(int data) { //logN
            arr.add(data);

            int x = arr.size()-1; // child index
            int par = (x-1)/2; //parent index

            while(arr.get(x) < arr.get(par)) { //o(logn)
                //swap
                int temp = arr.get(x);
                arr.set(x,arr.get(par));
                arr.set(par,temp);
            }
        }
public int peek() {
    return arr.get(0);

}
    }
    public static void main(String args[]) {
        heap h = new heap();
        h.add(8);
        h.add(9);
        System.out.println(h.arr);
        System.out.println(h.peek());
    }
}
