import java.util.ArrayList;

public class SnapshotStringBuilder {
    private record IntPair(int start, int end) {
    }

    private StringBuilder strBuilder = new StringBuilder();
    private ArrayList<IntPair> snapshot = new ArrayList<>();

    public SnapshotStringBuilder undo() {
        if (snapshot.size() > 0) {
            int index = snapshot.size() - 1;
            strBuilder.delete(snapshot.get(index).start, snapshot.get(index).end);
            snapshot.remove(snapshot.size() - 1);
        } else {
            System.out.println("Снапшот пустой!");
        }

        return this;
    }

    public SnapshotStringBuilder append(String str) {
        snapshot.add(new IntPair(strBuilder.length(), strBuilder.length() + str.length()));
        strBuilder.append(str);
        return this;
    }

    public String value() {
        return strBuilder.toString();
    }
}
