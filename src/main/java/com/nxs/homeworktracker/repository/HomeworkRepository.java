package com.nxs.homeworktracker.repository;

import com.nxs.homeworktracker.entity.Homework;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HomeworkRepository extends JpaRepository<Homework,Long> {
    List<Homework> findAllByStatus(String status);
    List<Homework> findAllByStudentId(Long studentId);
}
