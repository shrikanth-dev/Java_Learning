public class MenuApp {
    public static void main(String[] args) {
        int choice = 2;

        switch (choice) {
            case 1:
                System.out.println("Home");
                break;
            case 2:
                System.out.println("profile");
                break;
            case 3:
                System.out.println("Settings");
                break;
            case 4:
                System.out.println("Logout");
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
