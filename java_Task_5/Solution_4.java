import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;



public class Solution_4 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("enter your birth date (yyyy-mm-dd): ");
        String input = in.nextLine();



        LocalDate birthDate = LocalDate.parse(input);  
        LocalDate currentDate = LocalDate.now();


        Period age = Period.between(birthDate, currentDate);

       System.out.println("Your age is: " 
                + age.getYears() + " years, "
                + age.getMonths() + " months, and "
                + age.getDays() + " days.");


        in.close();

    }
}