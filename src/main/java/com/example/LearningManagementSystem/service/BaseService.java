package com.example.LearningManagementSystem.service;

import com.example.LearningManagementSystem.exception.ResourceNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.function.Function;


public abstract class BaseService<E, ID, REQUEST, RESPONSE> {

    protected final JpaRepository<E, ID> jpaRepository;

    public BaseService(JpaRepository<E, ID> jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    public Page<RESPONSE> getAll(Pageable pageable, Function<E, RESPONSE> mapper) {
        return jpaRepository.findAll(pageable)
                .map(mapper);

    }

    public RESPONSE getById(ID id, Function<E, RESPONSE> mapper, String message) {
        return jpaRepository.findById(id)
                .map(mapper)
                .orElseThrow(() -> new ResourceNotFoundException(message));
    }

    public void deleteById(ID id, String message) {
        if(!jpaRepository.existsById(id)) {
            throw  new ResourceNotFoundException(message);
        }

        jpaRepository.deleteById(id);
    }
}
