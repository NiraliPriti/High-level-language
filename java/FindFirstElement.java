import java.util.*;

public class FindFirstElement{
    public static void main(String[] args){
        List<Integer> myList = Arrays.asList(1,2,3,4,5,6);
        myList.stream()
                .findFirst()
                .ifPresent(System.out::println);
    }
}