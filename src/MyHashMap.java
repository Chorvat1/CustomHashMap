public class MyHashMap<K, V> {

    private static class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node<K, V>[] table;
    private int size;
    private static final int CAPACITY = 16;

    public MyHashMap() {
        table = new Node[CAPACITY];
    }

    private int getIndex(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        return Math.abs(key.hashCode()) % table.length;
    }

    public void put(K key, V value) {
        int index = getIndex(key);
        Node<K, V> currentNode = table[index];

        if (currentNode == null) {
            table[index] = new Node<>(key, value, null);
            size++;
        } else {
            while (currentNode != null) {
                if (currentNode.key.equals(key)) {
                    currentNode.value = value;
                    return;
                }

                if (currentNode.next == null) {
                    currentNode.next = new Node<>(key, value, null);
                    size++;
                    return;
                }

                currentNode = currentNode.next;
            }
        }
    }

    public V get(K key) {
        int index = getIndex(key);

        Node<K, V> currentNode = table[index];

        while (currentNode != null) {
            if (currentNode.key.equals(key)) {
                return currentNode.value;
            }
            currentNode = currentNode.next;
        }
        return null;
    }

    public V remove(K key) {
        int index = getIndex(key);

        Node<K, V> currentNode = table[index];
        Node<K, V> previousNode = null;

        while (currentNode != null) {
            if (currentNode.key.equals(key)) {
                if (previousNode == null) {
                    table[index] = currentNode.next;
                } else {
                    previousNode.next = currentNode.next;
                }

                size--;
                return currentNode.value;
            }

            previousNode = currentNode;
            currentNode = currentNode.next;
        }

        return null;
    }

    public int size() {
        return size;
    }
}