package block6;

public class Pr27 {
    public static void main(String[] args) {
        hashtab dict = new hashtab();
        dict.hashtabInit();

        String[][] data = {
                {"apple",   "яблоко"},
                {"banana",  "банан"},
                {"cherry",  "вишня"},
                {"dog",     "собака"},
                {"elephant","слон"},
                {"fox",     "лиса"},
                {"grape",   "виноград"},
                {"horse",   "лошадь"},
                {"iguana",  "игуана"},
                {"jaguar",  "ягуар"}
        };
        for (String[] pair : data) {
            dict.hashtabAdd(pair[0], pair[1]);
        }

        System.out.println("После добавления 10 элементов:");
        dict.hashtabPrint();

        // демонстрация поиска
        System.out.println("Поиск по ключу 'fox':" + dict.hashtabLookup("fox"));
        System.out.println("Поиск по ключу 'apple':" + dict.hashtabLookup("apple"));
        System.out.println("Поиск по ключу 'zebra':" + dict.hashtabLookup("zebra"));

        // демонстрация удаления
        System.out.println("\nУдаляем ключ 'cherry':" + dict.hashtabDelete("cherry"));
        System.out.println("Удаляем ключ 'zebra':" + dict.hashtabDelete("zebra"));

        System.out.println("\nПовторный поиск 'cherry' после удаления:" + dict.hashtabLookup("cherry"));

        System.out.println("\nСловарь после удаления:");
        dict.hashtabPrint();
    }
}
