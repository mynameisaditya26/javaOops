import java.awt.*;
public class gridL{
    public static void main(String args[]){
        Frame f = new Frame("GridLayout");
        f.setLayout(new GridLayout(2, 2));
        f.add(new Button("1"));  
        f.add(new Button("2")); 
        f.add(new Button("3")); 
        f.add(new Button("4"));
        f.setSize(400, 300);
        f.setVisible(true);       
    }
}