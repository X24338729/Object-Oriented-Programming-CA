/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package homeenergymanagerapp.appliances;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Puts a background picture behind all the components of a screen.
 *
 * @author Emre Cholakoglu
 */
public class BackgroundHelper {

    public static void setBackground(JFrame frame, String fileName) {
        java.net.URL url = BackgroundHelper.class.getResource("/images/" + fileName);
        if (url == null) {
            return;   // picture not found, keep the normal background
        }

        // make the picture the same size as the screen
        int width = frame.getContentPane().getWidth();
        int height = frame.getContentPane().getHeight();
        Image picture = new ImageIcon(url).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);

        // put the picture in a label on the lowest layer, behind everything else
        JLabel background = new JLabel(new ImageIcon(picture));
        background.setBounds(0, 0, width, height);
        frame.getLayeredPane().add(background, Integer.valueOf(Integer.MIN_VALUE));

        // make the normal background see-through so the picture shows
        ((JPanel) frame.getContentPane()).setOpaque(false);
    }
}