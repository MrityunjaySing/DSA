package Arrays.arraylist;

public class ArrayListExample {
    public static void main(String[] args) {
        // Example of using ArrayList in Java
        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();

        // Adding elements to the ArrayList
        list.add(10);
        list.add(20);
        list.add(30);

        // Displaying the ArrayList
        System.out.println("ArrayList: " + list);

        // Accessing elements
        System.out.println("First element: " + list.get(0));

        // Removing an element
        list.remove(1); // Removes the element at index 1 (20)
        System.out.println("After removal: " + list);

        // Size of the ArrayList
        System.out.println("Size of ArrayList: " + list.size());
    }
}
