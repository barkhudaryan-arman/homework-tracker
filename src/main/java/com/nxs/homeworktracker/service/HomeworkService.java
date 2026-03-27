package com.nxs.homeworktracker.service;

import com.nxs.homeworktracker.entity.Homework;
import com.nxs.homeworktracker.entity.User;
import com.nxs.homeworktracker.repository.HomeworkRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HomeworkService {

    private final HomeworkRepository homeworkRepository;
    private final UserService userService;
    private final JdbcTemplate jdbcTemplate;

    @Transactional
    public Homework submitHomework(Long studentId, String title, String githubUrl){
        User student =  userService.findById(studentId);

        Homework homework = new Homework();
        homework.setStudent(student);
        homework.setTitle(title);
        homework.setGithubUrl(githubUrl);

        return homeworkRepository.save(homework);
    }

    public List<Homework> getPendingHomework(){
        return homeworkRepository.findAllByStatus("IN_PROGRESS");
    }

    @Transactional
    public Homework checkHomework(Long homeworkId, String newStatus, String comment){
        Homework homework = homeworkRepository.findById(homeworkId)
                .orElseThrow(() -> new RuntimeException("Домашка не найдена!"));

        homework.setStatus(newStatus);
        homework.setMentorComment(comment);

        return homeworkRepository.save(homework);
    }

    public Integer getApprovedHomeworksCount(){
        String sql = "SELECT COUNT(*) FROM homework WHERE status = 'APPROVED'";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }
}
