package Methods;

public class Reverse_Array {
    public static void swap(int arr[]) {
        int a=0;
        int b = arr.length-1;
        while(a=b){
            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;
            a++;
        }
    }
}
public class main{
    public static void main(int)
}