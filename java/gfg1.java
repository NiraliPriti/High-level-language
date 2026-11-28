
public class gfg1 {
    public static int getSecondLargest(int[] arr) {
        
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for( int num : arr){
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        return (secondLargest == Integer.MIN_VALUE) ? -1 : secondLargest;
    }
    public static void main(String[] args) {
        System.out.println("Second Largest element from array");
        int arr[] = {10, 20, 4, 45, 99};
        int result = getSecondLargest(arr);
        System.out.println( result);   
    }
}