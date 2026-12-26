import java.util.Iterator;
import java.util.ArrayList;

public class itr{
    public static void main(String args[]){
        ArrayList<String>names = new ArrayList<>();
        names.add("Aditya");
        names.add("Kritika");
        names.add("22 yrs old");
        names.add("sreejita");
        names.add("etc...");

        Iterator<String>itr1= names.iterator();  // iterator pattern
        while(itr1.hasNext()){
            System.out.println(itr1.next());
        }
        for(String name : names){  // for each
            System.out.println(name);
        }
    }
}







import java.util.ArrayList;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        Iterator<Integer> itr = numbers.iterator();

        while (itr.hasNext()) {

            int n = itr.next();

            if (n == 30) {
                itr.remove();
            }
        }

        System.out.println(numbers);
    }
}




interface MyIterator {
    boolean hasNext();
    int next();
}

class NumberCollection {

    private int[] numbers = {10, 20, 30, 40};

    public MyIterator getIterator() {

        return new MyIterator() {

            int index = 0;

            public boolean hasNext() {
                return index < numbers.length;
            }

            public int next() {
                return numbers[index++];
            }
        };
    }
}

public class Main {
    public static void main(String[] args) {

        NumberCollection collection = new NumberCollection();

        MyIterator itr = collection.getIterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}



