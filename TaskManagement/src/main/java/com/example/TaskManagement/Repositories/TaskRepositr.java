package com.example.TaskManagement.Repositories;

import com.example.TaskManagement.Model.TaskManagement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepositr extends JpaRepository<TaskManagement,Long> {

}
