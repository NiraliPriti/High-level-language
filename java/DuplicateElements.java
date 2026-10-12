import java.util.*;
import java.util.stream.Collectors;

public class DuplicateElements {
    public static void getDataWithoutDuplicates(List<Integer> myList) {
            myList.stream().distinct().forEach(noDuplicateData-> System.out.println(noDuplicateData));

        }
    public static void main(String args[]){
        List<Integer> myList = Arrays.asList(10,15,8,49,98,25,98,32,15,5,6,78,987,67,67,67,15,15,15,15);
        // Set<Integer> set = new HashSet<>();
        // myList.stream()
        //         .filter(n-> !set.add(n))
        //         .forEach(System.out::println);
        //above will show elemnts more time repeated more time it will show like n-1 times

        Set<Integer> set = myList.stream()
                                    .filter(n->Collections.frequency(myList,n)>1)
                                    .collect(Collectors.toSet());

        //print array that will only show duplicate elements at one time 
        System.out.println("Duplicate elements" + set);

        System.out.println("Show all ements without printing may time it will show only one time ");
        getDataWithoutDuplicates(myList);
        

    
    }
}
