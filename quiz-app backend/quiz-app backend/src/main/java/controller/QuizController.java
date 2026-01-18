package controller;


import com.example.quizapp.model.QuizAnswerRequest;
import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.model.QuizResultResponse;
import com.example.quizapp.service.QuizService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/quiz")
public class QuizController {


    private final QuizService service;


    public QuizController(QuizService service) {
        this.service = service;
    }


    @GetMapping("/questions")
    public ResponseEntity<List<QuizQuestion>> getQuestions() {
        return ResponseEntity.ok(service.getQuestions());
    }


    @PostMapping("/submit")
    public ResponseEntity<QuizResultResponse> submitQuiz(@RequestBody QuizAnswerRequest request) {
        return new ResponseEntity<>(service.submitQuiz(request), HttpStatus.OK);
    }
}