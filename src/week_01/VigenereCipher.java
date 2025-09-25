package week_01;
public class VigenereCipher {
    public static String encrypt(String text, String key) {
        StringBuilder res = new StringBuilder();
        text = text.toUpperCase();
        key = key.toUpperCase();
        for (int i = 0, j = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                int k = key.charAt(j % key.length()) - 'A';
                c = (char)((c - 'A' + k) % 26 + 'A');
                j++;
            }
            res.append(c);
        }
        return res.toString();
    }
    public static String decrypt(String text, String key) {
        StringBuilder res = new StringBuilder();
        text = text.toUpperCase();
        key = key.toUpperCase();
        for (int i = 0, j = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                int k = key.charAt(j % key.length()) - 'A';
                c = (char)((c - 'A' - k + 26) % 26 + 'A');
                j++;
            }
            res.append(c);
        }
        return res.toString();
    }
}
