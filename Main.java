
public class Main {
    public static void main(String[] args) {
        System.out.println("Student Management System");

        Login login = new Login();

        boolean result = login.authenticate("admin", "1234");

        if (result) {
            System.out.println("Welcome to Dashboard");
        }
    }
}
