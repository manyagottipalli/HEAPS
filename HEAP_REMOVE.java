// import java.util.*;
// public class HEAP_REMOVE {
//     private void heapfiy(int i) {
//         int left = 2*i+1;
//         int right = 2*1+2;
//         int minIdx = i;
// if(left < arr.size() && arr.get(minIdx > arr.get(left))) {
//     minIdx = left;
// }
// if(right < arr.size() && arr.get(minIdx > arr.get(right))) {
//     minIdx = right;
// }
// if(minIdx != i) { // After removal of el thenthe root is not mnium then swap
// // SWAP
//     int temp = arr.get(i);
//     arr.set(i,arr.get(minIdx));
//     arr.set(minIdx,temp);
//     heapfiy(minIdx); // if the before nodes are set and to set another remaining nodes if those are corrupted
// }
//     }

//     public int remove() {
//         //step-1 swap first and last
//         int data = arr.get(0);
//         arr.set(0,arr.size()-1);
//         arr.set(arr.size()-1,temp);
//         //step-2 delete last
//         arr.remove(arr.size()-1);
//         // step-3 heapfiy
//         heapfiy(0);
//         return data;
//     }
    
// }


import java.util.*;

public class HEAP_REMOVE {

    ArrayList<Integer> arr = new ArrayList<>();

    // Heapify function
    private void heapify(int i) {
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        int minIdx = i;

        if (left < arr.size() && arr.get(minIdx) > arr.get(left)) {
            minIdx = left;
        }

        if (right < arr.size() && arr.get(minIdx) > arr.get(right)) {
            minIdx = right;
        }

        if (minIdx != i) {
            // swap
            int temp = arr.get(i);
            arr.set(i, arr.get(minIdx));
            arr.set(minIdx, temp);

            heapify(minIdx);
        }
    }

    // Remove root from heap
    public int remove() {
        int data = arr.get(0);

        // Step 1: swap first and last
        int temp = arr.get(0);
        arr.set(0, arr.get(arr.size() - 1));
        arr.set(arr.size() - 1, temp);

        // Step 2: delete last element
        arr.remove(arr.size() - 1);

        // Step 3: heapify
        heapify(0);

        return data;
    }

    // Add element to heap
    public void add(int data) {
        arr.add(data);

        int x = arr.size() - 1;
        int parent = (x - 1) / 2;

        while (x > 0 && arr.get(x) < arr.get(parent)) {
            int temp = arr.get(x);
            arr.set(x, arr.get(parent));
            arr.set(parent, temp);
            x = parent;
            parent = (x - 1) / 2;
        }
    }

    public static void main(String[] args) {
        HEAP_REMOVE heap = new HEAP_REMOVE();

        heap.add(3);
        heap.add(4);
        heap.add(1);
        heap.add(5);
      
        System.out.println("Removed element: " + heap.remove());

        }

       
    }



