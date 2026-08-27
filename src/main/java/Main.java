public class Main {
    public static void main(String[] args) {
        SnapshotStringBuilder obj = new SnapshotStringBuilder();

        obj.undo();
        obj.append("Привет!");
        System.out.println(obj.value());
        obj.append("Как дела?");
        System.out.println(obj.value());
        obj.undo();
        System.out.println(obj.value());
        obj.undo().undo();
    }
}
