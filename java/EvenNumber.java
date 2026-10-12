//given a list of integers, find out all the  even numbers that exist in the list using Stream functions

import java.util.*;
public class EvenNumber{
    // public static void main(String args[]){
    //     List<Integer> list = Arrays.asList(10,15,8,49,25,98,32);
    //     list.stream().filter(n -> n%2 == 0).forEach(System.out::println);

    // }

    public static int[] findevennumbers(int[] arr){
        return Arrays.stream(arr).filter(num -> num % 2 == 0).toArray();
    }
    public static void main(String args[]){

        int[] arr = { 10, 15, 8, 49, 25, 98, 32};
        System.out.println(findevennumbers(arr));
    }
}
