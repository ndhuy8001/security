package week_01;
public class RailFenceCipher {
    public static String encrypt(String text, int numRails) {
        if (numRails <= 1) return text;
        StringBuilder[] rails = new StringBuilder[numRails];
        for (int i=0;i<numRails;i++) rails[i]=new StringBuilder();
        int rail=0,dir=1;
        for (char c:text.toCharArray()){
            rails[rail].append(c);
            if(rail==0)dir=1;
            else if(rail==numRails-1)dir=-1;
            rail+=dir;
        }
        StringBuilder res=new StringBuilder();
        for (StringBuilder sb:rails) res.append(sb);
        return res.toString();
    }
    public static String decrypt(String cipher, int numRails){
        if (numRails<=1)return cipher;
        boolean[][] mark=new boolean[numRails][cipher.length()];
        int rail=0,dir=1;
        for (int i=0;i<cipher.length();i++){
            mark[rail][i]=true;
            if(rail==0)dir=1; else if(rail==numRails-1)dir=-1;
            rail+=dir;
        }
        char[][] railChars=new char[numRails][cipher.length()];
        int index=0;
        for (int r=0;r<numRails;r++){
            for (int c=0;c<cipher.length();c++){
                if(mark[r][c]&&index<cipher.length()) railChars[r][c]=cipher.charAt(index++);
            }
        }
        StringBuilder res=new StringBuilder();
        rail=0;dir=1;
        for (int i=0;i<cipher.length();i++){
            res.append(railChars[rail][i]);
            if(rail==0)dir=1;else if(rail==numRails-1)dir=-1;
            rail+=dir;
        }
        return res.toString();
    }
}
