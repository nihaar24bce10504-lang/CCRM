package edu.ccrm.service;

import java.util.List;
import java.util.Optional;

public interface Persistable<T> {
    void save(T item);
    Optional<T> findById(String id);
    List<T> findAll();
    boolean delete(String id);
    default int count() {
        return findAll().size();
    }
}