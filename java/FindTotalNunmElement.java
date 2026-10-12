import java.util.*;

public class FindTotalNunmElement{
    public static void main(String[] args){
        List<Integer> myList = new ArrayList<>(Arrays.asList(10,15,20,8,949,39,45,78,98,453,78));
        myList.add(1,1);
        myList.remove(0);
        long count = myList.stream().count();
        System.out.println(count);
        System.out.println("Show first element: ");
        myList.stream().findFirst()
                        .ifPresent(System.out::println);

        int[] arr = {10,15,8,2,34,56,77,2,8};
        System.out.println("Array count: " + Arrays.stream(arr).boxed().count());
    }
}