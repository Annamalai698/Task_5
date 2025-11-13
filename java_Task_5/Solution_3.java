import java.util.List;
import java.util.Arrays;
import java.util.function.Predicate;
import java.util.stream.Collectors;
  

public class Solution_3 {
    public static void main(String[] args) {
          
       List<String>students = Arrays.asList("Arun","Annamalai","Bala","Akash","Kumar","Ravi","Ajay","Anjali","Mani","Rohan");

       Predicate<String>startsWithA = name -> name.startsWith("A");

       List<String>specialStudents = students.stream()
             .filter(startsWithA)
             .collect(Collectors.toList());

      System.out.println("Students getting special gift: " + specialStudents);
    }
}