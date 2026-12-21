import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter how many Options of things do you wanna randomly pick?");
        int inputs = scanner.nextInt();
        ArrayList<String> Options = new ArrayList<String>();
        scanner.nextLine();
        for(int i = 0;i < inputs;i++)
        {
            System.out.println("Enter your Options (either in int or string)");
            String input = scanner.nextLine();
            Options.add(input);
        }
            Random random = new Random();
            int picker = random.nextInt(Options.size());
            System.out.print(Options.get(picker));
    }
}
