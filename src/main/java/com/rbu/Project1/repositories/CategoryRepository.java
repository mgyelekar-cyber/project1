package com.rbu.Project1.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rbu.Project1.entities.Category;
import com.rbu.Project1.entities.Task;
import com.rbu.Project1.entities.User;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
	public User findByUserId(Long userId);
	
	public List<Task> findTasksByUserId(Long userId);
	public List<Task> findCategoryByUserId(Long userId);
	public Category findByName(String name);
 
}
