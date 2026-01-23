package com.vasu.demo.Service;

import java.util.List;

import com.vasu.demo.Entity.ToDoList;

public interface ToDoListService {

    List<ToDoList> getAllTasks();

    ToDoList addTask(ToDoList todolist);

    ToDoList updateTask(int id, ToDoList todolist);

    void deleteTask(int id);
}
