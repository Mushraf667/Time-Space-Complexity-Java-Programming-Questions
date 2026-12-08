public class ReverseArray {
    public static void main(String[] args) {
        int[] arr={10,20,1,2,3,9};
        System.out.println("Reversed array:");
        for(int i=arr.length-1;i>=0;i--){
            System.out.println(arr[i]);
        }
    }
}
