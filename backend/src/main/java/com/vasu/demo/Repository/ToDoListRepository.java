package com.vasu.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vasu.demo.Entity.ToDoList;

public interface ToDoListRepository extends JpaRepository<ToDoList,Integer> {

}
