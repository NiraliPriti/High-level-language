import java.util.*;

public class SortValues{
    public static void main(String args[]){
        List<Integer> myList = Arrays.asList(10,15,24,78,554,34,23,78,98);

        myList.stream()
                .sorted()
                .forEach(System.out::println);

        System.out.println("Sort in decending order: ");
        myList.stream()
                .sorted(Collections.reverseOrder())
                .forEach(System.out::println);
    }
}