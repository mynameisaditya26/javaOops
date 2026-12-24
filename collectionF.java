
import java.util.*;

public class collectionF {
    public static void main(String args[]) {

        // ArrayList:
        // ArrayList is a resizable array implementation of the List interface.
        // It maintains insertion order, allows duplicates, and supports index-based access.
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Java1");
        arrayList.add("Java2");
        arrayList.add("Java3");
        arrayList.add(1, "Java6");

        System.out.println("ArrayList: " + arrayList);
        System.out.println("Element: " + arrayList.get(2));
        System.out.println("Size: " + arrayList.size());
        System.out.println("Contains Java3: " + arrayList.contains("Java3"));
        System.out.println("Removed: " + arrayList.remove(2));
        System.out.println("After removal: " + arrayList);

        // LinkedList:
        // LinkedList is a doubly linked list implementation of the List and Deque interfaces.
        // It maintains insertion order, allows duplicates, and supports operations at both ends.
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Java");
        linkedList.add("Java1");
        linkedList.add("Java2");
        linkedList.addFirst("Java3");
        linkedList.addLast("Java4");

        System.out.println("\nLinkedList: " + linkedList);
        System.out.println("First: " + linkedList.getFirst());
        System.out.println("Last: " + linkedList.getLast());
        System.out.println("Removed first: " + linkedList.removeFirst());
        System.out.println("After removal: " + linkedList);

        // Vector:
        // Vector is a resizable array implementation of the List interface.
        // It maintains insertion order, allows duplicates, and its methods are synchronized.
        Vector<Integer> vector = new Vector<>();
        vector.add(10);
        vector.add(20);
        vector.add(30);
        vector.add(40);

        System.out.println("\nVector: " + vector);
        System.out.println("Element: " + vector.get(1));
        System.out.println("Size: " + vector.size());
        vector.remove(Integer.valueOf(20));
        System.out.println("After removal: " + vector);

        // PriorityQueue:
        // PriorityQueue is a queue that processes elements according to their priority.
        // By default, the smallest element has the highest priority.
        // It does not guarantee sorted order when the entire queue is printed.
        Queue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(30);
        priorityQueue.offer(10);
        priorityQueue.offer(50);
        priorityQueue.offer(20);

        System.out.println("\nPriorityQueue: " + priorityQueue);
        System.out.println("Peek: " + priorityQueue.peek());
        System.out.println("Removed: " + priorityQueue.poll());
        System.out.println("Removed: " + priorityQueue.poll());
        System.out.println("Removed: " + priorityQueue.poll());
        System.out.println("Removed: " + priorityQueue.poll());
        System.out.println("After poll: " + priorityQueue);

        // ArrayDeque:
        // ArrayDeque is a resizable-array implementation of the Deque interface.
        // It supports insertion and removal at both ends and does not allow null elements.
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.addFirst(10);
        deque.addLast(20);
        deque.addFirst(5);
        deque.addLast(30);

        System.out.println("\nArrayDeque: " + deque);
        System.out.println("First: " + deque.getFirst());
        System.out.println("Last: " + deque.getLast());
        System.out.println("Removed first: " + deque.removeFirst());
        System.out.println("Removed last: " + deque.removeLast());
        System.out.println("After removal: " + deque);

        // HashSet:
        // HashSet is a Set implementation that stores unique elements using hashing.
        // It does not guarantee insertion order and allows at most one null element.
        Set<Integer> hashSet = new HashSet<>();
        hashSet.add(30);
        hashSet.add(10);
        hashSet.add(20);
        hashSet.add(10);

        System.out.println("\nHashSet: " + hashSet);
        System.out.println("Contains 20: " + hashSet.contains(20));
        hashSet.remove(30);
        System.out.println("After removal: " + hashSet);

        // LinkedHashSet:
        // LinkedHashSet is a Set implementation that uses hashing and a linked structure.
        // It stores unique elements and maintains insertion order.
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Java");
        linkedHashSet.add("Python");
        linkedHashSet.add("C++");
        linkedHashSet.add("Java");

        System.out.println("\nLinkedHashSet: " + linkedHashSet);
        linkedHashSet.remove("Python");
        System.out.println("After removal: " + linkedHashSet);

        // TreeSet:
        // TreeSet is a Set implementation that stores unique elements in sorted order.
        // It uses a tree-based structure and generally provides logarithmic-time operations.
        TreeSet<Integer> treeSet = new TreeSet<>();
        treeSet.add(30);
        treeSet.add(10);
        treeSet.add(50);
        treeSet.add(20);
        treeSet.add(10);

        System.out.println("\nTreeSet: " + treeSet);
        System.out.println("First: " + treeSet.first());
        System.out.println("Last: " + treeSet.last());
        System.out.println("Removed: " + treeSet.remove(30));
        System.out.println("After removal: " + treeSet);

        // HashMap:
        // HashMap stores data as key-value pairs using hashing.
        // Keys must be unique, values can be duplicated, and iteration order is not guaranteed.
        // It allows one null key and multiple null values.
        Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(1, "Java");
        hashMap.put(2, "Python");
        hashMap.put(3, "C++");
        hashMap.put(2, "JavaScript");

        System.out.println("\nHashMap: " + hashMap);
        System.out.println("Value for key 1: " + hashMap.get(1));
        System.out.println("Contains key 2: " + hashMap.containsKey(2));
        System.out.println("Contains value C++: " + hashMap.containsValue("C++"));
        hashMap.remove(3);
        System.out.println("After removal: " + hashMap);

        // LinkedHashMap:
        // LinkedHashMap stores key-value pairs using hashing and a linked structure.
        // It maintains insertion order by default and does not allow duplicate keys.
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(1, "Java");
        linkedHashMap.put(2, "Python");
        linkedHashMap.put(3, "C++");

        System.out.println("\nLinkedHashMap: " + linkedHashMap);
        linkedHashMap.remove(2);
        System.out.println("After removal: " + linkedHashMap);

        // TreeMap:
        // TreeMap stores key-value pairs in sorted order of keys.
        // It does not allow duplicate keys and generally provides logarithmic-time operations.
        // Natural ordering is used by default; null keys are not permitted.
        Map<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(3, "C++");
        treeMap.put(1, "Java");
        treeMap.put(2, "Python");

        System.out.println("\nTreeMap: " + treeMap);
        System.out.println("Value for key 2: " + treeMap.get(2));
        System.out.println("First key: " + ((TreeMap<Integer, String>) treeMap).firstKey());
        System.out.println("Last key: " + ((TreeMap<Integer, String>) treeMap).lastKey());
        treeMap.remove(2);
        System.out.println("After removal: " + treeMap);
    }
}
