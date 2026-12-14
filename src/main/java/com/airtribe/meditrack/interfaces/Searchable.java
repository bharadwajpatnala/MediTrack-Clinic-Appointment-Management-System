package com.airtribe.meditrack.interfaces;
import java.util.List;
public interface Searchable<T> {

    List<T> search(String keyword);

    default boolean hasResults(List<T> results) {
        return results != null && !results.isEmpty();
    }
}
