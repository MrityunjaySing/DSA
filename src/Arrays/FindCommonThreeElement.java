package Arrays;
//sorted array use
public class FindCommonThreeElement {
    public static void main(String[] args) {
        int arr[]={1,2,30,40,50,60};
        int arr1[]={3,4,5,40,60,70};
        int arr2[]={6,8,40,60,100,101,102};
        int x=0,y=0,z=0;
        while (x<arr.length && y<arr1.length && z<arr2.length){
            if (arr[x]==arr1[y] && arr1[y] == arr2[z]){
                System.out.println(arr[x]);
                x++;
                y++;
                z++;
            } else if (arr[x]>arr1[y]) {
                y++;
            } else if (arr[y]>arr2[z]) {
                z++;
            }else {
                x++;
            }
        }
    }
}
