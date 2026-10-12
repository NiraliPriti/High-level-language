
import java.util.*;

public class FindMaxElement {
    public static void main (String[] args){
        List<Integer> myList = Arrays.asList(10,10,20,30,45,56,78,98,32,15);
        int max = myList.stream()
                        .max(Integer::compare)
                        .get();

        System.out.println(max);
    }
}