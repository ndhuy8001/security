Project: MaHoaCoDien_Full
Contains implementations for classical symmetric ciphers:
- Caesar
- Vigenere
- RailFence
- Playfair
- Transposition
- Autokey

How to run:
- Open with IntelliJ IDEA (create project from existing sources)
- Run week_01.MainForm (simple Swing UI)

Notes:
- For Caesar and RailFence: Key must be an integer (shift or number of rails).
- For Vigenere and Autokey: Key is a text string.
- For Playfair: Key is a text string; letter J is treated as I.
- For Transposition: Key is now a **list of column numbers separated by commas**, e.g. `9,11,5,2,3,6,8,1,4,7,10`.
  This matches the example in the practical book.
  Plaintext will be placed into a grid and read according to the column order.

Example:
Plaintext: `PhuocNguyen`
Key (Transposition): `9,11,5,2,3,6,8,1,4,7,10`
Ciphertext: `ynchuNuPoge`
