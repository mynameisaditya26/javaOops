import java.awt.*;

public class MyWindow {
    public static void main(String args[]){
        Frame f = new Frame("Hello World");
        f.setSize(400, 300);
        f.setLayout(new FlowLayout());
        Label l = new Label("Label 1");
        Button b = new Button("Click me");
        f.add(l);
        f.add(b);
        f.setVisible(true);
    }
}
