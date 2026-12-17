package HW;

import java.util.Arrays;

public class Sort_Type
{
    //Insertion
    public void Insertion(int arr[])
    {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;


            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    //Merge
    public void mergeSort(int[] arr) {
        if (arr != null && arr.length > 1) {
            mergeSortRecursive(arr, 0, arr.length - 1);
        }
    }

    // The actual recursive merge sort function
    private void mergeSortRecursive(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            // Sort left and right parts
            mergeSortRecursive(arr, left, mid);
            mergeSortRecursive(arr, mid + 1, right);

            // Join two pieces together
            merge(arr, left, mid, right);
        }
    }

    // Function that combines two sequential parts
    private void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        // Break down arrays
        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        // Merge operation
        int i = 0, j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        // Copy remaining elements
        while (i < n1) {
            arr[k++] = L[i++];
        }
        while (j < n2) {
            arr[k++] = R[j++];
        }
    }


    //Heap
        private void heapify(int arr[], int n, int i) {

            // Initialize largest as root
            int largest = i;

            // left index = 2*i + 1
            int l = 2 * i + 1;

            // right index = 2*i + 2
            int r = 2 * i + 2;

            // If left child is larger than root
            if (l < n && arr[l] > arr[largest]) {
                largest = l;
            }

            // If right child is larger than largest so far
            if (r < n && arr[r] > arr[largest]) {
                largest = r;
            }

            // If largest is not root
            if (largest != i) {
                int temp = arr[i];
                arr[i] = arr[largest];
                arr[largest] = temp;

                // Recursively heapify the affected sub-tree
                heapify(arr, n, largest);
            }
        }

        // Main function to do heap sort
        public void heapSort(int arr[]) {
            int n = arr.length;

            // Build heap (rearrange array)
            for (int i = n / 2 - 1; i >= 0; i--) {
                heapify(arr, n, i);
            }

            // One by one extract an element from heap
            for (int i = n - 1; i > 0; i--) {

                // Move current root to end
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;

                // Call max heapify on the reduced heap
                heapify(arr, i, 0);
            }
        }



   //Quick
   public void quickSort(int[] arr) {
       if (arr != null && arr.length > 1) {
           quickSortRecursive(arr, 0, arr.length - 1);
       }
   }

    // Auxiliary recursive quick sort function
    private void quickSortRecursive(int[] arr, int low, int high) {
        // Recurse only into the smaller partition and loop over the larger one.
        // The original last-element pivot and partition rule remain unchanged.
        while (low < high) {
            int pivotIndex = partition(arr, low, high);
            if (pivotIndex - low < high - pivotIndex) {
                quickSortRecursive(arr, low, pivotIndex - 1);
                low = pivotIndex + 1;
            } else {
                quickSortRecursive(arr, pivotIndex + 1, high);
                high = pivotIndex - 1;
            }
        }
    }

    // Splits array with pivot
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    // Swaps two elements
    private void swap(int[] arr, int i, int j) {
        if (i != j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }


    //for descending arrays
    public int[] descendingSort(int[] arr) {
        if (arr == null || arr.length <= 1) return arr;

        // Sort ascending
        Arrays.sort(arr);

        // Turn it upside down
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }

        return arr;
    }
}




