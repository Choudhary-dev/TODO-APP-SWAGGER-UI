package com.chandan.todotask.controller;

import com.chandan.todotask.constant.TaskStatus;
import com.chandan.todotask.entity.Task;
import com.chandan.todotask.service.ITaskService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@Slf4j
public class TaskController {


    @Autowired
    private ITaskService taskService;


    @PostMapping("/create-task")
    public ResponseEntity<String> addTask(@RequestBody Task newTask){

        Long taskId = taskService.createTask(newTask);

        return new ResponseEntity<>("Task created with this"+taskId, HttpStatus.CREATED);

    }


    @GetMapping("/{id}")
    public  ResponseEntity<Task> getTask(@PathVariable Long id){


         Task task = taskService.findByIdTask(id);

         return  ResponseEntity.ok(task);
    }


    @GetMapping("/all")
    public ResponseEntity<List<Task>> getAllTasks(){


        List<Task> allTask  = taskService.findAllTask();


        return ResponseEntity.ok(allTask);
    }


    @PutMapping("/update/{id}")
   public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task updatedTask){

        Task updatedTask1 = taskService.updateTask(updatedTask, id);

        return new ResponseEntity<Task>(updatedTask1, HttpStatus.OK);



    }

    @PatchMapping("/changetask/{taskId}/{taskStatus}")
    public  ResponseEntity<Task> changetask(@PathVariable Long taskId, @PathVariable TaskStatus taskStatus){


        Task t = taskService.changeTaskStatus(taskId, taskStatus);

        return  new ResponseEntity<Task>(t, HttpStatus.OK);

    }

    @DeleteMapping("/deletetask/{id}")
   public  void deleteTask(@PathVariable Long id){

        taskService.deleteByIdTask(id);
    }



}
