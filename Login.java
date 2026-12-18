
public class Login {
    public boolean authenticate(String username, String password) {
        if (username.equals("admin") && password.equals("1234")) {
            System.out.println("Login Successful");
            return true;
        } else {
            System.out.println("Invalid Username or Password");
            return false;
        }
    }
}
