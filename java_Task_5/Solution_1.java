import java.util.List;
import java.util.stream.Stream;
import java.util.stream.Collectors;



public class Solution_1 {
    public static void main(String[] args) {

        Stream<String> names = Stream.of("aBc","d","ef");

        List<String> upperCase = names.map(s -> s.toUpperCase())
                                 .collect(Collectors.toList());

        System.out.println(upperCase);
    }

}