import java.util.*;
public class collectionF {
    public static void main(String args[]){
        // list
        // List<String> arrayList = new ArrayList<>();
        // arrayList.add("Java");
        // arrayList.add("Java1");
        // arrayList.add("Java2");
        // arrayList.add("Java3");
        // arrayList.add("Java4");
        // arrayList.add("Java5");
        // arrayList.add(1, "Java6");  
        // System.out.println(arrayList);
        // System.out.println(arrayList.get(2));
        // System.out.println(arrayList.size());
        // System.out.println(arrayList.contains("Java3"));
        // System.out.println(arrayList.remove(2));
        // System.out.println(arrayList);
        //linkedlist
        // List<String> linkedlist = new LinkedList<>();
        // linkedlist.add("Java");
        // linkedlist.add("Java1");
        // linkedlist.add("Java2");
        // linkedlist.addFirst("Java3");
        // linkedlist.addLast("Java4");
        // System.out.println(linkedlist);
        // System.out.println(linkedlist.getFirst());
        // System.out.println(linkedlist.getLast());
        // System.out.println(linkedlist.removeFirst());
        // System.out.println(linkedlist);
        //vector
        // List<Integer> vector = new Vector<>();
        // vector.add(10);
        // vector.add(20);
        // vector.add(30);        

        Queue<Integer> priorityQueue = new PriorityQueue<>();

        priorityQueue.offer(30);
        priorityQueue.offer(10);
        priorityQueue.offer(50);
        priorityQueue.offer(20);

        System.out.println("PriorityQueue: " + priorityQueue);
        System.out.println("Removed (smallest): " + priorityQueue.poll());
        System.out.println("Removed (smallest): " + priorityQueue.poll());
        System.out.println("Removed (smallest): " + priorityQueue.poll());
        System.out.println("Removed (smallest): " + priorityQueue.poll());
        System.out.println("After poll: " + priorityQueue);
    }
}