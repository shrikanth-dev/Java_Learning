public class Login {
    public static void main(String[] args) {
       boolean isEmailValid = true;
       boolean isPasswordValid = true;

       boolean canLogin = isEmailValid && isPasswordValid;

       System.out.println("Can login: " + canLogin);
    } 
}