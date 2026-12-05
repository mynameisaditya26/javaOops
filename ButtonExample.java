import java.awt.*;
import java.awt.event.*;

public class ButtonExample {
    public static void main(String args[]){
        Frame f = new Frame("Begin with Event");
        Button b = new Button("Click me");
        Label l = new Label("Waiting...");
        f.setLayout(new FlowLayout());
        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                l.setText("Button clicked");    
            }
        });
        f.add(b);
        f.add(l);
        f.setSize(300, 150);
        f.setVisible(true);
    }
}
