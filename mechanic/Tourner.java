package mechanic;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Tourner {
    public static void main(String[] args) {
        //image
        ImageIcon icon = new ImageIcon("icon.png");

        //boutton avec l'image
        JButton button = new JButton(icon);

        // Pour appeler une fonction qui existe deja
        button.addActionListener(new ActionListener() {
           
            public void actionPerformed(ActionEvent e) {
                //action a implimenter
            }
        });



    }


}