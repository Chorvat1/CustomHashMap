
public class Main {
    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 35);

        System.out.println(map.get("Alice"));
        System.out.println(map.get("Bob"));
        System.out.println(map.get("Charlie"));

        map.put("Alice", 99);
        System.out.println(map.get("Alice"));

        System.out.println(map.remove("Bob"));
        System.out.println(map.get("Bob"));

        System.out.println(map.size());
    }
}
