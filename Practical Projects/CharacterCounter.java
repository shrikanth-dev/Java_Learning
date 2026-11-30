public class CharacterCounter {
    public static void main(String[] args) {
        String text = "Java Programming 2026";

        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;

        System.out.println("Original String: "+text);

        String loweredText = text.toLowerCase();

        for (int i = 0; i < loweredText.length(); i++) {
            char ch = loweredText.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                }else {
                consonants++;
            }
            } else if (ch >= '0' && ch <= '9') {
                digits++;
            } else if (ch == ' ') {
                spaces++;
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);

        String reversed = new StringBuilder(text)
        .reverse()
        .toString();

        System.out.println("reversed text: "+reversed);
    }
}
