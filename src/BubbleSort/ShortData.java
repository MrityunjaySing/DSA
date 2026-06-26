package BubbleSort;
//
//public class shortdata {
//    public static void main(String[] args) {
//        short[] arr = {3, 1, 5, 4, 2};
//        bubble(arr);
//        for (short s : arr) {
//            System.out.print(s + " ");
//        }
//    }
//    static void bubble(short[] arr){
//        for (int i = 0; i < arr.length-1; i++) {
//            boolean flag = false;
//            for (int j = 1; j < arr.length-i; j++) {
//                if(arr[j]<arr[j-1]){
//                    // swap
//                    short temp = arr[j];
//                    arr[j] = arr[j-1];
//                    arr[j-1] = temp;
//                    flag = true;
//                }
//
//            }
//            if (!flag) {
//                break;
//            }
//        }
//    }
//}


//public class ShortData {
//
//    public static void main(String[] args) {
//
//        short[] arr = {3, 1, 5, 4, 2};
//
//        bubble(arr);
//
//        for (short s : arr) {
//            System.out.print(s + " ");
//        }
//    }
//
//    static void bubble(short[] arr) {
//
//        for (int i = 0; i < arr.length - 1; i++) {
//
//            boolean flag = false;
//
//            for (int j = 0; j < arr.length - 1 - i; j++) {
//
//                if (arr[j] > arr[j + 1]) {
//
//                    // swap
//                    short temp = arr[j];
//
//                    arr[j] = arr[j + 1];
//
//                    arr[j + 1] = temp;
//
//                    flag = true;
//                }
//            }
//
//            // already sorted
//            if (!flag) {
//                break;
//            }
//        }
//    }
//}


public class ShortData {

    public static void main(String[] args) {

        short[] arr = {3, 1, 5, 4, 2};

        bubble(arr);

        for (short s : arr) {
            System.out.print(s + " ");
        }
    }

    static void bubble(short[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    swap(arr, j, j + 1);

                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    static void swap(short[] arr, int first, int second) {

        short temp = arr[first];

        arr[first] = arr[second];

        arr[second] = temp;
    }
}
