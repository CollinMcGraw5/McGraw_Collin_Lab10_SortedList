import java.util.ArrayList;

public class SortedList {
    private ArrayList<String> list;

    public SortedList() {
        list = new ArrayList<>();
    }

    // Add element in sorted order
    public void add(String value) {
        int index = findInsertIndex(value);
        list.add(index, value);
    }

    // Binary search to find insertion index
    private int findInsertIndex(String value) {
        int low = 0, high = list.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = value.compareTo(list.get(mid));
            if (cmp == 0) return mid;
            else if (cmp < 0) high = mid - 1;
            else low = mid + 1;
        }
        return low;
    }

    // Binary search for searching
    public int search(String value) {
        int low = 0, high = list.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = value.compareTo(list.get(mid));
            if (cmp == 0) return mid;
            else if (cmp < 0) high = mid - 1;
            else low = mid + 1;
        }
        return -low - 1; // not found, insertion point
    }

    public ArrayList<String> getList() {
        return list;
    }
}