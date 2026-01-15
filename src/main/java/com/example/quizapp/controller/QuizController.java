
package com.example.quizapp.controller;

import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

 private final QuizService service;

 public QuizController(QuizService service) {
  this.service = service;
 }

 @GetMapping("/questions")
 public List<Map<String,Object>> getQuestions() {
  return service.getQuestions();
 }

 @PostMapping("/submit")
 public Map<String,Integer> submit(@RequestBody Map<String,Map<Integer,String>> body) {
  return service.submit(body.get("answers"));
 }

 @PostMapping("/question")
 public String add(@RequestBody QuizQuestion q) {
  service.add(q);
  return "Question added";
 }
}
