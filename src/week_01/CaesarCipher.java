package week_01;
public class CaesarCipher {
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        shift = shift % 26;
        for (char c : text.toUpperCase().toCharArray()) {
            if (Character.isLetter(c)) {
                char ch = (char) ((c - 'A' + shift + 26) % 26 + 'A');
                result.append(ch);
            } else result.append(c);
        }
        return result.toString();
    }
    public static String decrypt(String text, int shift) {
        return encrypt(text, -shift);
    }
}
