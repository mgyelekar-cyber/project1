package com.rbu.Project1.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rbu.Project1.entities.Task;
@Repository
public interface TaskRepository extends JpaRepository<Task, Long > {
	public List<Task> findByUserId(String Id);
}
