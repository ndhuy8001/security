package week_01;

import java.util.*;

public class TranspositionCipher {

    // ===== MÃ HÓA (ENCRYPT) =====
    public static String encrypt(String plaintext, String key) {
        plaintext = plaintext.replaceAll("\\s+", ""); // bỏ khoảng trắng

        // Parse key thành mảng số nguyên
        int[] keyOrder = parseKey(key);
        int cols = keyOrder.length;
        int rows = (int) Math.ceil((double) plaintext.length() / cols);

        // Tạo bảng để xếp plaintext theo hàng
        char[][] table = new char[rows][cols];
        int idx = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (idx < plaintext.length())
                    table[r][c] = plaintext.charAt(idx++);
                else
                    table[r][c] = 'X'; // padding X
            }
        }

        // Đọc ra theo thứ tự cột dựa vào keyOrder
        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < cols; k++) {
            int col = keyOrder[k] - 1; // trừ 1 vì key = 1..n
            for (int r = 0; r < rows; r++) {
                sb.append(table[r][col]);
            }
        }
        return sb.toString();
    }

    // ===== GIẢI MÃ (DECRYPT) =====
    public static String decrypt(String cipher, String key) {
        int[] keyOrder = parseKey(key);
        int cols = keyOrder.length;
        int rows = (int) Math.ceil((double) cipher.length() / cols);

        // Tạo bảng để xếp ciphertext theo cột
        char[][] table = new char[rows][cols];
        int idx = 0;

        for (int k = 0; k < cols; k++) {
            int col = keyOrder[k] - 1;
            for (int r = 0; r < rows; r++) {
                if (idx < cipher.length())
                    table[r][col] = cipher.charAt(idx++);
                else
                    table[r][col] = 'X';
            }
        }

        // Đọc bảng theo hàng để lấy plaintext
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                sb.append(table[r][c]);
            }
        }

        // Bỏ X padding cuối
        return sb.toString().replaceAll("X+$", "");
    }

    // ===== parse key thành mảng số nguyên =====
    private static int[] parseKey(String key) {
        // Tách key theo dấu phẩy
        String[] parts = key.split(",");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i].trim());
        }
        return arr;
    }
}
