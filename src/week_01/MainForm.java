package week_01;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.nio.file.*;
import java.io.*;
public class MainForm extends JFrame {
    private JComboBox<String> cmbAlgo;
    private JTextArea txtPlain, txtCipher;
    private JTextField txtKey;
    private JButton btnEncrypt, btnDecrypt, btnOpen, btnSave;
    public MainForm(){
        setTitle("Ma hoa doi xung co dien - Tong hop (1.1 - 1.7)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800,600);
        setLocationRelativeTo(null);
        initComponents();
    }
    private void initComponents(){
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cmbAlgo = new JComboBox<>(new String[] {"Caesar","Vigenere","RailFence","Playfair","Transposition","Autokey"});
        txtKey = new JTextField(20);
        top.add(new JLabel("Chon thuat toan:"));
        top.add(cmbAlgo);
        top.add(new JLabel("Key / Tham so:"));
        top.add(txtKey);
        btnEncrypt = new JButton("Encrypt");
        btnDecrypt = new JButton("Decrypt");
        btnOpen = new JButton("Open File");
        btnSave = new JButton("Save File");
        top.add(btnEncrypt); top.add(btnDecrypt); top.add(btnOpen); top.add(btnSave);
        getContentPane().add(top, BorderLayout.NORTH);
        txtPlain = new JTextArea();
        txtCipher = new JTextArea();
        JScrollPane sp1 = new JScrollPane(txtPlain);
        JScrollPane sp2 = new JScrollPane(txtCipher);
        sp1.setBorder(BorderFactory.createTitledBorder("Plaintext"));
        sp2.setBorder(BorderFactory.createTitledBorder("Ciphertext"));
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, sp1, sp2);
        split.setDividerLocation(300);
        getContentPane().add(split, BorderLayout.CENTER);
        // actions
        btnEncrypt.addActionListener(e -> doEncrypt());
        btnDecrypt.addActionListener(e -> doDecrypt());
        btnOpen.addActionListener(e -> {
            JFileChooser c = new JFileChooser();
            if (c.showOpenDialog(this)==JFileChooser.APPROVE_OPTION){
                try { String content = Files.readString(c.getSelectedFile().toPath()); txtPlain.setText(content); }
                catch(Exception ex){ JOptionPane.showMessageDialog(this, ex.getMessage()); }
            }
        });
        btnSave.addActionListener(e -> {
            JFileChooser c = new JFileChooser();
            if (c.showSaveDialog(this)==JFileChooser.APPROVE_OPTION){
                try { Files.writeString(c.getSelectedFile().toPath(), txtCipher.getText()); }
                catch(Exception ex){ JOptionPane.showMessageDialog(this, ex.getMessage()); }
            }
        });
    }
    private void doEncrypt(){
        String algo = (String)cmbAlgo.getSelectedItem();
        String plain = txtPlain.getText();
        String key = txtKey.getText();
        try {
            String out = "";
            switch(algo){
                case "Caesar":
                    int shift = Integer.parseInt(key.trim());
                    out = CaesarCipher.encrypt(plain, shift);
                    break;
                case "Vigenere":
                    out = VigenereCipher.encrypt(plain, key);
                    break;
                case "RailFence":
                    int r = Integer.parseInt(key.trim());
                    out = RailFenceCipher.encrypt(plain, r);
                    break;
                case "Playfair":
                    out = PlayfairCipher.encrypt(plain, key);
                    break;
                case "Transposition":
                    out = TranspositionCipher.encrypt(plain, key);
                    break;
                case "Autokey":
                    out = AutokeyCipher.encrypt(plain, key);
                    break;
            }
            txtCipher.setText(out);
            JOptionPane.showMessageDialog(this, "Encrypt xong!");
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Loi: " + ex.getMessage());
        }
    }
    private void doDecrypt(){
        String algo = (String)cmbAlgo.getSelectedItem();
        String cipher = txtCipher.getText();
        String key = txtKey.getText();
        try {
            String out = "";
            switch(algo){
                case "Caesar":
                    int shift = Integer.parseInt(key.trim());
                    out = CaesarCipher.decrypt(cipher, shift);
                    break;
                case "Vigenere":
                    out = VigenereCipher.decrypt(cipher, key);
                    break;
                case "RailFence":
                    int r = Integer.parseInt(key.trim());
                    out = RailFenceCipher.decrypt(cipher, r);
                    break;
                case "Playfair":
                    out = PlayfairCipher.decrypt(cipher, key);
                    break;
                case "Transposition":
                    out = TranspositionCipher.decrypt(cipher, key);
                    break;
                case "Autokey":
                    out = AutokeyCipher.decrypt(cipher, key);
                    break;
            }
            txtPlain.setText(out);
            JOptionPane.showMessageDialog(this, "Decrypt xong!");
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Loi: " + ex.getMessage());
        }
    }
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            new MainForm().setVisible(true);
        });
    }
}
