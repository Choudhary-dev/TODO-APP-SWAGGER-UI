package com.chandan.todotask.service;

import com.chandan.todotask.constant.TaskStatus;
import com.chandan.todotask.entity.Task;

import java.util.List;

public interface ITaskService {

    public Long createTask(Task task);
    public Task findByIdTask(Long id);
    public List<Task> findAllTask();
    public Task updateTask(Task updatedTask,Long id);
    public Task changeTaskStatus(Long id, TaskStatus status);
    public void deleteByIdTask(Long id);
}
