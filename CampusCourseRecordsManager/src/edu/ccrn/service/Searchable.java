package edu.ccrm.service;

import java.util.List;
import java.util.function.Predicate;

public interface Searchable<T> {
    List<T> search(Predicate<T> predicate);
    
    default List<T> findAllActive() {
        return search(item -> {
            try {
                // Using reflection-like pattern with instanceof and method calls
                if (item instanceof edu.ccrm.domain.Person) {
                    return ((edu.ccrm.domain.Person) item).isActive();
                }
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }
}