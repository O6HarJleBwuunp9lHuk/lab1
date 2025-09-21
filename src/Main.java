public class Main {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        map.put("apple", 10);
        map.put("apple", 10);
        map.put("orange", 30);
        map.put("grape", 40);
        map.put("melon", 50);
        map.put(null, 0);

        System.out.println("Вся мапа: " + map);
        System.out.println("Размер: " + map.size());

        System.out.println("\nВСЕ ЭЛЕМЕНТЫ В MAP");
        System.out.println(map);

        System.out.println("\nПРОВЕРКА МЕТОДОВ");
        System.out.println("get('apple'): " + map.get("apple"));
        System.out.println("get('watermelon'): " + map.get("watermelon"));
        System.out.println("get(null): " + map.get(null));
        System.out.println("containsKey('banana'): " + map.containsKey("banana"));
        System.out.println("Удаляем 'banana': " + map.remove("banana"));
        System.out.println("Удаляем null: " + map.remove(null));
        System.out.println("Мапа после удаления: " + map.toString());
        System.out.println("Размер: " + map.size());

    }
}
