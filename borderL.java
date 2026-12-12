import java.awt.*;
public class borderL{
    public static void main(String args[]){
        Frame f = new Frame("BorderLayout");
        f.setLayout(new BorderLayout());
        f.add(new Button("Top"), BorderLayout.NORTH);
        f.add(new Button("Bottom"), BorderLayout.SOUTH);
        f.add(new Button("Left"), BorderLayout.WEST);
        f.add(new Button("Right"), BorderLayout.EAST);        
        f.add(new Button("Center"), BorderLayout.CENTER);
        f.setSize(400, 300);
        f.setVisible(true);
    }
}