import java.util.*;
public class heap_sort {
    
        public static void heapify(int arr[],int i,int n) {
            int left = 2*i+1;
            int right = 2*i+2;
            int maxidx = i;
            if(left < n && arr[left] > arr[maxidx]) {
                maxidx = left;
            }
             if(right < n && arr[right] > arr[maxidx]) {
                maxidx = right;
            }
            if(maxidx != i) {
                //swap
                int temp = arr[i];
                arr[i] = arr[maxidx];
                arr[maxidx] = temp;
                heapify(arr,maxidx,n);
            }

        }
        public static void heapsort(int arr[]) {
            // step-1 build maxheap
            int n = arr.length;
            for(int i=n/2; i>=0; i--) {
                heapify(arr,i,n);
            }
            // step-2 push the largest element at the end
            for(int i=n-1; i>0; i--) {
                //swap
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;
                heapify(arr,0,1);
            }

        }
        public static void main(String args[]) {
            int arr[]={1,2,3,5,3};
            heapsort(arr);
            //print
            for(int i=0; i<arr.length; i++) {
                System.out.println(arr[i] + " ");
            }
        }

    }
    

