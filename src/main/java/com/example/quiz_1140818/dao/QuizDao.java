package com.example.quiz_1140818.dao;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.quiz_1140818.entity.Quiz;
import com.example.quiz_1140818.response.BasicRes;

import jakarta.transaction.Transactional;

@Repository
public interface QuizDao extends JpaRepository<Quiz, Integer>{
	
	@Modifying
	@Transactional
	@Query(value = "insert into quiz (title, description, start_date, end_date, is_publish)" //
			+ " values (?1, ?2, ?3, ?4, ?5)",nativeQuery = true)
	public void create(String title,String description, LocalDate startDate, //
			LocalDate endDate, boolean publish);
	
	@Query(value = "select max(id) from quiz",nativeQuery = true)
	public int selectMaxId();
	

}
