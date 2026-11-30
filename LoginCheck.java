public class LoginCheck {
    public static void main(String[] args) {
        String email = "user@gmail.com";
        String password = "java123";

        if("user@gmail.com".equals(email)) {
            if ("java123".equals(password)) {
                System.out.println("Login successful!");
            } else {
                System.out.println("Incorrect password.");
            }
        } else {
            System.out.println("Email not found.");
        }
    }
}
