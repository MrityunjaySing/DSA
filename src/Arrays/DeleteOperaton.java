package Arrays;

public class DeleteOperaton {
    static int findelement(int arr[], int n, int key) {
        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                return i;

            }
        }
        return -1;
    }

    static int delete(int arr[], int n, int key) {
        int pos = findelement(arr, n, key);
        if (pos == -1) {
            System.out.println("elemt is not found");
            return n;
        }
        for (int i = pos; i < n - 1; i++) {
            arr[i] = arr[i + 1];

        }
        return n - 1;
    }

    public static void main(String[] args) {
        int i;
        int arr[] = {10, 50, 30, 40, 20};
        int n = arr.length;
        int key = 30;
        System.out.println("before deletion");
        for (i = 0; i <n; i++)
            System.out.println(arr[i] + "");

        n = delete(arr, n, key);
        System.out.println("after deletion");
        for (int j = 0; j <n; j++)
            System.out.println(arr[i]);

    }
}

