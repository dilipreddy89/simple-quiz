package com.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class QuizApp {
    static final String[] Q = {"Which keyword creates an object?", "Size of int in Java?", "Which loop runs at least once?", "Which operator is the ternary operator?", "JVM stands for?"};
    static final String[][] O = {{"new","this","static"},{"2 bytes","4 bytes","8 bytes"},{"for","while","do-while"},{"?:","&&","=="},{"Java Virtual Machine","Java Variable Method","Joint Value Mode"}};
    static final int[] A = {0, 1, 2, 0, 0};

    public static void main(String[] args) { SpringApplication.run(QuizApp.class, args); }

    @GetMapping("/questions")
    public List<Map<String, Object>> questions() {
        List<Map<String, Object>> list = new ArrayList<>();
        for (int i = 0; i < Q.length; i++) {
            Map<String, Object> m = new HashMap<>();
            m.put("q", Q[i]); m.put("options", O[i]);
            list.add(m);
        }
        return list;
    }

    @PostMapping("/submit")
    public Map<String, Object> submit(@RequestBody int[] answers) {
        int score = 0;
        for (int i = 0; i < A.length && i < answers.length; i++) score += (answers[i] == A[i]) ? 1 : 0;
        return Map.of("score", score, "total", A.length);
    }
}
