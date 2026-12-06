
package za.ac.tut.ui;

import java.awt.Color;
import javax.swing.JFrame;

/**
 *
 * @author makhu
 */
public class MyFirstFrame extends JFrame{
    public MyFirstFrame (){
        setTitle("MyFirstFrame");
        setSize(200, 250);
        setResizable(true);
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setForeground(Color.red);
        setVisible(true);
    }
}
