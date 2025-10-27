public class LargestElement {
 
    public static int Largest_element(int[] arr){
        int largest =  Integer.MIN_VALUE;
        int sl = 0;
        for(int i=0;i<arr.length;i++){
        if(arr[i]> largest){
            sl = largest;
            largest = arr[i];

        }else if(arr[i]> sl && arr[i] != largest){
            sl = arr[i];
        }
        }
        return sl;

    }

    public static void main(String[] args) {
        int[] arr = {12,34,56,99,32,89,99};
        int ans = Largest_element(arr);
        System.out.println("ans is"+ ans);
    }
}
