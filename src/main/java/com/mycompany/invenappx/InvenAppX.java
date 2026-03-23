package com.mycompany.invenappx;

// Tambahkan baris import ini agar program mengenali UIManager dan Color
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;
import java.awt.Color;

/**
 * @author vesper
 */
public class InvenAppX {

    public static void main(String[] args) {
        // 1. Aktifkan tema modern
        try {
            // Kita panggil setup() agar seluruh tampilan jadi modern
            FlatLightLaf.setup();
            
            // 2. Custom sudut agar bulat (border-radius ala CSS)
            UIManager.put("Button.arc", 15);
            UIManager.put("Component.arc", 15);
            UIManager.put("TextComponent.arc", 15);
            
            // 3. Set warna ke tombol (Forest Mist Green)
            // Ini akan otomatis membuat SEMUA tombol di aplikasi berwarna hijau kalem
            UIManager.put("Button.background", new Color(85, 107, 47));
            UIManager.put("Button.foreground", Color.WHITE);
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Jalankan frame login Anda
        java.awt.EventQueue.invokeLater(() -> {
            // Pastikan nama class "loginForm" sesuai dengan file yang Anda buat
            // Jika file Anda namanya LoginForm.java (L besar), ubah di sini juga
                new loginForm().setVisible(true);
        });
    }
}