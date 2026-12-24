import java.io.*;
class Student implements Serializable {
    int id = 101;
    String name = "Aditya";
}
public class serialization {
    public static void main(String args[]) throws Exception {
        // Serialization: Writing object to a file
        Student s = new Student();
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("student.txt"));
        out.writeObject(s);
        out.close();
        // Deserialization: Reading object from a file
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("student.txt"));
        Student s1 = (Student) in.readObject();
        in.close();
        System.out.println(s1.id);
        System.out.println(s1.name);
    }
}
