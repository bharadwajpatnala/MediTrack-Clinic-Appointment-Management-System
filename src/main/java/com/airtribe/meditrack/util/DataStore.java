package com.airtribe.meditrack.util;
import java.util.*;

public class DataStore<T> implements Iterable<T> {

    private final Map<String,T> data = new LinkedHashMap<String,T>();

    public void add(String id, T value) {
        data.put(id, value);
    }

    public T get(String id) {
        return data.get(id);
    }

    public T remove(String id) {
        return data.remove(id);
    }

    public Collection<T> getAll() {
        return Collections.unmodifiableCollection(data.values());
    }

    public boolean contains(String id) {
        return data.containsKey(id);
    }

    public int size() {
        return data.size();
    }

    @Override
    public Iterator<T> iterator() {
        return getAll().iterator();
    }
}
