package com.example.TaskManagement.Service;

import com.example.TaskManagement.Model.TaskManagement;
import com.example.TaskManagement.Repositories.TaskRepositr;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServices{

    @Autowired
    TaskRepositr taskRepositr;

    public String createTask(TaskManagement task) {
        taskRepositr.save(task);
        return "Task created";
    }

    public List<TaskManagement> showTasks() {
        return taskRepositr.findAll();
    }
    public TaskManagement showTaskById(long taskNum) {
        return taskRepositr.findById(taskNum).orElse(null);


    }



    public void removeTasksById(long taskNum) {
        taskRepositr.deleteById(taskNum);
    }

    public void removeAllTasks() {
        taskRepositr.deleteAll();
    }


    public String update(long taskNum, TaskManagement taskManagement) {

        TaskManagement existing = taskRepositr.findById(taskNum).orElse(null);


        if(existing == null) {
            return "Task not found";
        }

        else {

            existing.setTitle(taskManagement.getTitle());
            existing.setTitleDescription(taskManagement.getTitleDescription());
            existing.setPriorityLevel(taskManagement.getPriorityLevel());
            existing.setStatus(taskManagement.getStatus());
            existing.setDueDate(taskManagement.getDueDate());

            taskRepositr.save(existing);
            return "Task updated";
        }
    }
}
