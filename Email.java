import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your Email:");
        String Email = scanner.nextLine();

        String username = Email.substring(0,Email.indexOf("@"));
        String domain = Email.substring(Email.indexOf("@"));

        System.out.print("username:" + username);
        System.out.print("Domain: " + domain);

        scanner.close();
    }
}
