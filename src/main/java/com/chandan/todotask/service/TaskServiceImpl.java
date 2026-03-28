package com.chandan.todotask.service;

import com.chandan.todotask.constant.TaskStatus;
import com.chandan.todotask.entity.Task;
import com.chandan.todotask.exception.RecordNotFoundException;
import com.chandan.todotask.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements  ITaskService{


    @Autowired
    private TaskRepository taskRepository;


    @Override
    public Long createTask(Task task) {
        Task savedTask= taskRepository.save(task);
        return savedTask.getTaskId();
    }

    @Override
    public Task findByIdTask(Long id) {

        Task task = taskRepository.findById(id).orElseThrow(()->new RecordNotFoundException("task not found"));

        return task;
    }

    @Override
    public List<Task> findAllTask() {
        return taskRepository.findAll();
    }

    @Override
    public Task updateTask(Task updatedTask,Long id) {

        Task task1 = taskRepository.findById(id).orElseThrow(()->new RecordNotFoundException("task not found"));

        task1.setTaskName(updatedTask.getTaskName());
        task1.setTaskDescription(updatedTask.getTaskDescription());
        task1.setTaskStatus(updatedTask.getTaskStatus());
        task1.setTaskdueDate(updatedTask.getTaskdueDate());

        taskRepository.save(task1);

        return  task1;
    }

    @Override
    public Task changeTaskStatus(Long id, TaskStatus status) {

        Task task = taskRepository.findById(id).orElseThrow(()->new RecordNotFoundException("task not found"));
        task.setTaskStatus(status);
        return taskRepository.save(task);
    }

    @Override
    public void deleteByIdTask(Long id) {

        taskRepository.deleteById(id);
    }
}
