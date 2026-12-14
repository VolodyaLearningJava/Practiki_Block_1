package block6;

public class hashtab {
    static class HashNode {
        String key;
        String value;
        HashNode next;

        HashNode(String key, String value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private static final int HASHTAB_SIZE = 128;
    private HashNode[] table;

    public int hashtabHash(String key) {
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = (31 * h + key.charAt(i)) % HASHTAB_SIZE;
        }
        return Math.abs(h);
    }

    public void hashtabInit() {
        table = new HashNode[HASHTAB_SIZE];
    }

    public void hashtabAdd(String key, String value) {
        int index = hashtabHash(key);
        HashNode current = table[index];

        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        // ключа нет, вставляем новый узел в начало цепочки
        HashNode node = new HashNode(key, value);
        node.next = table[index];
        table[index] = node;
    }

    public String hashtabLookup(String key) {
        int index = hashtabHash(key);
        HashNode current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public boolean hashtabDelete(String key) {
        int index = hashtabHash(key);
        HashNode current = table[index];
        HashNode prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public void hashtabPrint() {
        System.out.println("Содержимое хеш-таблицы:");
        for (int i = 0; i < HASHTAB_SIZE; i++) {
            HashNode current = table[i];
            while (current != null) {
                System.out.printf("Ведро %3d: [ключ = %s, значение = %s]%n", i, current.key, current.value);
                current = current.next;
            }
        }
    }
}
