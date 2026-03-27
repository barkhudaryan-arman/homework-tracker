package com.nxs.homeworktracker.controller;

import com.nxs.homeworktracker.entity.Homework;
import com.nxs.homeworktracker.service.HomeworkService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/homeworks")
@RequiredArgsConstructor
public class HomeworkController {

    private final HomeworkService homeworkService;

    record SubmitHomeworkRequest(Long studentId, String title, String githubUrl) {}

    record CheckHomeworkRequest(String newStatus, String comment){}

    @PostMapping("/submit")
    public ResponseEntity<Homework> submit(@RequestBody SubmitHomeworkRequest request){
        Homework homework = homeworkService.submitHomework(
                request.studentId,
                request.title,
                request.githubUrl
        );
        return ResponseEntity.ok(homework);
    }
    @GetMapping("/pending")
    public ResponseEntity<List<Homework>> getPending(){
        return ResponseEntity.ok(homeworkService.getPendingHomework());
    }
    @PutMapping("/{id}/check")
    public ResponseEntity<Homework> check(
            @PathVariable Long id,
            @RequestBody CheckHomeworkRequest request){
        Homework checkedHomework = homeworkService.checkHomework(
                id, request.newStatus(),
                request.comment
        );
        return ResponseEntity.ok(checkedHomework);
    }
    @GetMapping("/stats")
    public ResponseEntity<String> getStats() {
        Integer count = homeworkService.getApprovedHomeworksCount();
        return ResponseEntity.ok("Количество проверенных работ: " + count);
    }
}
