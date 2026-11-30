public class StringOperations {
    public static void main(String[] args) {
        String fullName = "Godugu Srikanth";

        System.out.println(fullName.length());
        System.out.println("First Character: "+fullName.charAt(0));
        System.out.println("Last Character: "+fullName.charAt(fullName.length()-1));
        System.out.println("upperCase: "+fullName.toUpperCase());
        System.out.println("lowerCase: "+fullName.toLowerCase());

        String searchWord = "Reddy";

        if (fullName.contains(searchWord)) {
            System.out.println(searchWord+"exists in the name.");
        } else {
            System.out.println(searchWord +" does not exist in name.");
        }

        String reversedName = new StringBuilder(fullName)
        .reverse()
        .toString();

        System.out.println("Reversed Name: "+reversedName);
    }
}
