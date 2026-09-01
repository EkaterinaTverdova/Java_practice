import java.util.HashMap;

public class CollectionFramework {
    private HashMap counter = new HashMap();

    public CollectionFramework countNumber(int[] array) {
        for (int index : array) {
            if (counter.containsKey(index) == true) {
                counter.put(index, (Integer) counter.get(index) + 1);
            } else {
                counter.put(index, 1);
            }
        }
        return this;
    }

    public CollectionFramework countChar(char[] array) {
        for (int i = 0; i <= array.length - 1; i++) {
            if (counter.containsKey(array[i]) == true) {
                counter.put(array[i], (Integer) counter.get(array[i]) + 1);
            } else {
                counter.put(array[i], 1);
            }
        }
        return this;
    }

    public void countPrint() {
        System.out.println(counter);
    }
}
