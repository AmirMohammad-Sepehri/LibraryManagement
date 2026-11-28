package com.example.librarymanagement.service.impl;
import com.example.librarymanagement.service.BaseService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public abstract class BaseServiceImpl<T, ID ,R extends JpaRepository<T,ID>> implements BaseService<T, ID> {

    protected final R repository;

    public BaseServiceImpl(R repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public T save(T entity) {
        preSave(entity);
        T saved = repository.save(entity);
        return postSave(saved);

    }
    @Override
    public T findById(ID id) {
        return repository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    @Override
    @Transactional
    public T update(T entity, ID id) {
        T updated = preUpdate(entity, id);
        T save = repository.save(updated);
        postUpdate(save, id);
        return save;
    }




    @Override
    @Transactional
    public void deleteById(ID id) {
        preDelete(id);
        repository.deleteById(id);
        postDelete(id);
    }


    @Override
    public List<T> findAll() {
        return repository.findAll();
    }

    @Override
    public Boolean existById(ID id) {
        return repository.existsById(id);
    }

    public void postDelete(ID id) {

    }

    public void preDelete(ID id) {

    }

    public void postUpdate(T entity, ID id) {

    }

    public T preUpdate(T entity, ID id) {
        return entity;
    }
    public T postSave(T saved) {
        return saved;
    }

    public void preSave(T entity) {

    }

}
