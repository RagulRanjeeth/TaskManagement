package com.example.TaskManagement.Controllers;

import com.example.TaskManagement.Model.TaskManagement;
import com.example.TaskManagement.Service.TaskServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskController {

    @Autowired
    private TaskServices taskServices;

    @PostMapping("/AllTasks/addTasks")
    public String createTask(@RequestBody TaskManagement task)
    {
        return taskServices.createTask(task);
    }

    @GetMapping("/AllTasks")
    public List<TaskManagement> showTask()
    {
        return taskServices.showTasks();
    }

    @GetMapping("/AllTasks/{taskNum}")
    public TaskManagement showTaskById(@PathVariable("taskNum") int taskNum)
    {
        return taskServices.showTaskById(taskNum);
    }

    @PutMapping("/AllTasks/updateTasks/{taskNum}")
    public String updateTask(@PathVariable long taskNum, @RequestBody TaskManagement taskManagement)
    {
        taskServices.update(taskNum, taskManagement);
        return "The task "+taskNum+" " + "is update";
    }

    @DeleteMapping("/AllTasks/{taskNum}")
    public String removeTasks(@PathVariable long taskNum)
    {
        taskServices.removeTasksById(taskNum);
        return "Deleting the Task" + taskNum;
    }

    @DeleteMapping("/AllTasks")
    public String removeAllTasks()
    {
        taskServices.removeAllTasks();
        return "All tasks are successful deleted";
    }

}
