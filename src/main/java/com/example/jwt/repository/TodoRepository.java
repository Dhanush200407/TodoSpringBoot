package com.example.jwt.repository;

import com.example.jwt.models.Todos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todos,Long> {

}