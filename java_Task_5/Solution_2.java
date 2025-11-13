import java.util.List;
import java.util.Arrays;
import java.util.function.Predicate;
import java.util.stream.Collectors;


public class Solution_2 {
    public static void main (String[] args){

        List<String>strings = Arrays.asList("abc","","bc","efg","abcd","","jkl");

        Predicate<String>nonEmpty = s ->! s.isEmpty();

        List<String>result = strings.stream()
               .filter(nonEmpty)
               .collect(Collectors.toList());

               System.out.println(result);
    }
}