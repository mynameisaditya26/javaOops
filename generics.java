class hello<T>{
    T value;
    hello(T value){
        this.value = value;
    }
    void display(){
        System.out.println("Value: " + value);
    }
}
public class generics {
    public static void main(String args[]){
        hello<Integer> h1 = new hello<>(1000);
        hello<String> h2 = new hello<>("Hello World");
        hello<Double> h3 = new hello<>(1000.0005);
        h1.display();
        h2.display();
        h3.display();
    }
}
