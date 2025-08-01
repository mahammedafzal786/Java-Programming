
import java.util.Scanner;


class BasicJava{
    public static void main(String[] args) {
        //single line Comment
        /**
         * 
         * multi-line Comment
         * 
         */


        System.out.println("Basics Of Java");


        //input/output in java
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter input : ");
        String input = sc.nextLine();

        System.out.println("Your Output : "+input);

        

    }
}