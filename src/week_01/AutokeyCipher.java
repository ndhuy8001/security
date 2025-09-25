package week_01;
public class AutokeyCipher {
    public static String encrypt(String text, String key) {
        text=text.toUpperCase();
        key=key.toUpperCase();
        StringBuilder fullKey = new StringBuilder(key);
        fullKey.append(text);
        StringBuilder res=new StringBuilder();
        for(int i=0;i<text.length();i++){
            char c=text.charAt(i);
            if(Character.isLetter(c)){
                int t=c-'A';
                int k=fullKey.charAt(i)-'A';
                res.append((char)((t+k)%26+'A'));
            }else res.append(c);
        }
        return res.toString();
    }
    public static String decrypt(String cipher, String key){
        cipher=cipher.toUpperCase();
        key=key.toUpperCase();
        StringBuilder res=new StringBuilder();
        StringBuilder runningKey = new StringBuilder(key);
        for(int i=0;i<cipher.length();i++){
            char c=cipher.charAt(i);
            if(Character.isLetter(c)){
                int k = (i < runningKey.length()) ? runningKey.charAt(i)-'A' : res.charAt(i-runningKey.length())-'A';
                int t=(c-'A'-k+26)%26;
                res.append((char)(t+'A'));
                runningKey.append((char)(t+'A'));
            } else {
                res.append(c);
            }
        }
        return res.toString();
    }
}
