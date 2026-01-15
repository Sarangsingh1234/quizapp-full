
package com.example.quizapp.service;

import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizService {
 private final QuizRepository repo;

 public QuizService(QuizRepository repo) {
  this.repo = repo;
 }

 public List<Map<String,Object>> getQuestions() {
  List<Map<String,Object>> list = new ArrayList<>();
  for (QuizQuestion q : repo.findAll()) {
   Map<String,Object> m = new HashMap<>();
   m.put("id", q.getId());
   m.put("question", q.getQuestion());
   m.put("options", List.of(q.getOptionA(), q.getOptionB(), q.getOptionC(), q.getOptionD()));
   list.add(m);
  }
  return list;
 }

 public Map<String,Integer> submit(Map<Integer,String> answers) {
  int score=0;
  for (var e:answers.entrySet()) {
   QuizQuestion q = repo.findById(e.getKey());
   if (q.getCorrectOption().equalsIgnoreCase(e.getValue())) score++;
  }
  return Map.of("score",score,"total",answers.size());
 }

 public void add(QuizQuestion q) {
  repo.save(q);
 }
}
