public class Main {
    public static void main(String[] args) {
        MyCollection<String> collection = new SimpleArrayCollection<>();

        collection.add("Apple");
        collection.add("Banana");
        collection.add("Orange");

        System.out.println("Contains Banana: " + collection.contains("Banana"));
        System.out.println("Size: " + collection.size());
        System.out.println("Is empty: " + collection.isEmpty());

        collection.remove("Banana");
        System.out.println("After remove, size: " + collection.size());

        collection.clear();
        System.out.println("After clear, is empty: " + collection.isEmpty());
    }
}