package com.example.task_manager;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController  //Says "I'm a REST API controller"
@RequestMapping("/api/tasks")  // Base URL for all methods 


public class TaskController {
    //our "database" (hardcoded list)
    private List<Task> tasks = Arrays.asList(
        new Task(1L, "Learn spring","watch tutorials",false),
        new Task(2L, "Built a project","create a task manager app",false),
        new Task(3L, "Deploy to cloud","Put it on the intrnet",true)
    );
    // @GetMapping
    // public List<Task>  getAllTasks(){
    //     return tasks;
    // }
    //GET /api/tasks/1 - get one task by id
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id){
        for(Task task: tasks){
            if(task.getId().equals(id)){
                return task;
            }
        }
        return null; //not found 
    }
} 