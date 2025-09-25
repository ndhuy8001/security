package week_01;

/**
 * Thuật toán mã hoá Playfair Cipher (phiên bản theo sách thực hành)
 * - Ghép I và J (chữ J coi như chữ I)
 * - Nếu hai chữ liên tiếp giống nhau thì chèn X vào giữa khi mã hoá
 * - Nếu chuỗi có độ dài lẻ thì thêm X ở cuối để padding
 * - Khi giải mã tự động xoá X chèn vào giữa 2 chữ giống nhau và X padding cuối
 */
public class PlayfairCipher {

    // Ma trận khoá 5x5
    private static char[][] keyTable;

    /**
     * Hàm mã hoá
     * @param plaintext bản rõ
     * @param key khoá
     * @return bản mã
     */
    public static String encrypt(String plaintext, String key) {
        prepareKeyTable(key);                // Chuẩn bị ma trận khoá
        plaintext = formatPlaintext(plaintext); // Xử lý bản rõ (chèn X, padding X)
        StringBuilder ciphertext = new StringBuilder();
        for (int i = 0; i < plaintext.length(); i += 2) {
            char a = plaintext.charAt(i);
            char b = plaintext.charAt(i + 1);
            int[] posA = findPosition(a);
            int[] posB = findPosition(b);

            // Cùng hàng -> lấy chữ bên phải
            if (posA[0] == posB[0]) {
                ciphertext.append(keyTable[posA[0]][(posA[1] + 1) % 5]);
                ciphertext.append(keyTable[posB[0]][(posB[1] + 1) % 5]);
            }
            // Cùng cột -> lấy chữ bên dưới
            else if (posA[1] == posB[1]) {
                ciphertext.append(keyTable[(posA[0] + 1) % 5][posA[1]]);
                ciphertext.append(keyTable[(posB[0] + 1) % 5][posB[1]]);
            }
            // Khác hàng khác cột -> tạo hình chữ nhật
            else {
                ciphertext.append(keyTable[posA[0]][posB[1]]);
                ciphertext.append(keyTable[posB[0]][posA[1]]);
            }
        }
        return ciphertext.toString();
    }

    /**
     * Hàm giải mã
     * @param ciphertext bản mã
     * @param key khoá
     * @return bản rõ (đã tự xoá X chèn vào giữa và X padding)
     */
    public static String decrypt(String ciphertext, String key) {
        prepareKeyTable(key); // Chuẩn bị ma trận khoá
        StringBuilder plaintext = new StringBuilder();
        for (int i = 0; i < ciphertext.length(); i += 2) {
            char a = ciphertext.charAt(i);
            char b = ciphertext.charAt(i + 1);
            int[] posA = findPosition(a);
            int[] posB = findPosition(b);

            // Cùng hàng -> lấy chữ bên trái
            if (posA[0] == posB[0]) {
                plaintext.append(keyTable[posA[0]][(posA[1] + 4) % 5]);
                plaintext.append(keyTable[posB[0]][(posB[1] + 4) % 5]);
            }
            // Cùng cột -> lấy chữ bên trên
            else if (posA[1] == posB[1]) {
                plaintext.append(keyTable[(posA[0] + 4) % 5][posA[1]]);
                plaintext.append(keyTable[(posB[0] + 4) % 5][posB[1]]);
            }
            // Khác hàng khác cột -> tạo hình chữ nhật
            else {
                plaintext.append(keyTable[posA[0]][posB[1]]);
                plaintext.append(keyTable[posB[0]][posA[1]]);
            }
        }
        // Sau khi giải mã xong, xoá X chèn giữa 2 chữ giống nhau và X padding cuối
        return cleanDecrypted(plaintext.toString());
    }

    /**
     * Tạo ma trận khoá 5x5
     * - Gộp J thành I
     * - Bỏ ký tự trùng lặp trong khoá
     * - Điền các chữ cái còn thiếu theo thứ tự ABC… (bỏ J)
     */
    private static void prepareKeyTable(String key) {
        key = key.toUpperCase().replaceAll("[^A-Z]", "").replace('J','I');
        StringBuilder sb = new StringBuilder();
        boolean[] used = new boolean[26];

        // Thêm các ký tự của khoá vào trước
        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if (c == 'J') c = 'I';
            if (!used[c - 'A']) {
                sb.append(c);
                used[c - 'A'] = true;
            }
        }
        // Điền các chữ cái còn lại (trừ J)
        for (char c = 'A'; c <= 'Z'; c++) {
            if (c == 'J') continue;
            if (!used[c - 'A']) {
                sb.append(c);
                used[c - 'A'] = true;
            }
        }
        // Đổ vào mảng 5x5
        keyTable = new char[5][5];
        for (int i = 0; i < 25; i++) {
            keyTable[i / 5][i % 5] = sb.charAt(i);
        }
    }

    /**
     * Định dạng bản rõ trước khi mã hoá:
     * - Chuyển uppercase
     * - Gộp J thành I
     * - Chèn X khi hai chữ giống nhau trong một cặp
     * - Thêm X padding nếu độ dài lẻ
     */
    private static String formatPlaintext(String text) {
        text = text.toUpperCase().replaceAll("[^A-Z]", "").replace('J','I');
        StringBuilder sb = new StringBuilder(text);
        for (int i = 0; i < sb.length() - 1; i += 2) {
            if (sb.charAt(i) == sb.charAt(i + 1)) {
                sb.insert(i + 1, 'X');
            }
        }
        if (sb.length() % 2 != 0) {
            sb.append('X');
        }
        return sb.toString();
    }

    /**
     * Tìm vị trí (hàng, cột) của ký tự trong ma trận khoá
     */
    private static int[] findPosition(char c) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (keyTable[i][j] == c) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    /**
     * Sau khi giải mã, xoá X được chèn giữa hai chữ giống nhau
     * và xoá X padding cuối cùng.
     *
     * Lưu ý: Nếu bản gốc thật sự có dạng A X A thì X sẽ bị xoá nhầm,
     * và nếu kết thúc bằng X cũng sẽ bị xoá. Nếu cần an toàn tuyệt đối,
     * nên lưu độ dài gốc để cắt chuẩn hơn.
     */
    private static String cleanDecrypted(String s) {
        StringBuilder sb = new StringBuilder(s);
        // Xoá X giữa hai chữ giống nhau: A X A -> A A
        for (int i = 1; i < sb.length() - 1; ) {
            if (sb.charAt(i) == 'X' && sb.charAt(i - 1) == sb.charAt(i + 1)) {
                sb.deleteCharAt(i);
            } else {
                i++;
            }
        }
        // Xoá X padding cuối
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == 'X') {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }
}
