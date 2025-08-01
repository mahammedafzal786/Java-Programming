
import java.util.Scanner;

class AreaOfCircle{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("Enter radius of Circle : ");
        float radius = sc.nextFloat();

        float area = 3.14f * radius * radius;

        System.out.println("Area of circle : "+area);
        
    }
}