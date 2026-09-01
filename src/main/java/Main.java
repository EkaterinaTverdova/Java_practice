import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        /*SnapshotStringBuilder obj = new SnapshotStringBuilder();

        obj.undo();
        obj.append("Привет!");
        System.out.println(obj.value());
        obj.append("Как дела?");
        System.out.println(obj.value());
        obj.undo();
        System.out.println(obj.value());
        obj.undo().undo();
         */

        CollectionFramework arrayNumInMap = new CollectionFramework();
        CollectionFramework arrayEmptyInMap = new CollectionFramework();
        CollectionFramework arrayCharInMap = new CollectionFramework();

        System.out.print("Количество чисел: ");
        int[] numberArray = {1,2,3,1,2,4,5,7,5,4,5,1};
        arrayNumInMap.countNumber(numberArray).countPrint();
        System.out.print("Пустой массив: ");
        int[] emptyArray = new int[5];
        arrayEmptyInMap.countNumber(emptyArray).countPrint();
        System.out.print("Количество символов: ");
        String text = "медведь";
        char[] charArray = text.toCharArray();
        arrayCharInMap.countChar(charArray).countPrint();


    }
}
