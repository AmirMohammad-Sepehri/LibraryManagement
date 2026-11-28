package com.example.librarymanagement.service;

import java.util.List;

public interface BaseService<T,ID>{
    T save(T entity);
    T findById(ID id);
    T update(T entity, ID id);
    void deleteById(ID id);
    List<T> findAll();
    Boolean existById(ID id);
}
