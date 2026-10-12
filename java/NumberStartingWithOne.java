import java.util.*;

// given a list of integers, find out all the numbers starting with 1 using stream functions 
public class NumberStartingWithOne{

    public static int[] numberStartingWithOne(int[] arr){
        return Arrays.stream(arr).filter(num-> String.valueOf(num).startsWith("1")).toArray();
    }
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,32);
        myList.stream()
                .map( s-> s +"") //Convert integer to string
                .filter(s -> s.startsWith("1"))
                .forEach(System.out::println);

        int[] arr = { 10,15, 8, 49, 25, 98, 32};

        int[] newArray = numberStartingWithOne(arr);

        System.out.print(Arrays.toString(newArray));


    }


} 


