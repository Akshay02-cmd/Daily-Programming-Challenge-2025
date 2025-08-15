public class Day1 {

    public static void sortColors(int[] arr) {
        if (arr == null || arr.length == 0) return;

        int low = 0;               
        int mid = 0;               
        int high = arr.length - 1; 

        while (mid <= high) {
            if (arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            }
        }
    }

    public static void main(String[] args) {
        int[][] tests = {
            {0, 1, 2, 1, 0, 2, 1, 0},
            {2, 2, 2, 2},
            {0, 0, 0, 0},
            {1, 1, 1, 1},
            {2, 0, 1},
            {}
        };

        for (int[] arr : tests) {
            sortColors(arr);
            System.out.print("[");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i]);
                if (i < arr.length - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
    }
}
