package day03;

import java.util.ArrayList;
import java.util.List;

public class PracticeList<T> {
    private final List<T> entries = new ArrayList<>();

    public void add(T entry) {
        entries.add(entry);
    }

    public T get(int index) {
        return entries.get(index);
    }

    public int size() {
        return entries.size();
    }
}
