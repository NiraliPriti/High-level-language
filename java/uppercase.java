import java.util.*;
import java.util.stream.Collectors;
public class uppercase{
    public static void main(String[] args){
        List<String> nameLst = Arrays.asList("John","Nirali","java")
                                    .stream()
                                    .map(String::toUpperCase)
                                    .collect(Collectors.toList());
        System.out.println(nameLst);
    }
}