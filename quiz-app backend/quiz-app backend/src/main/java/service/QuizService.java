package service;


import com.example.quizapp.model.QuizAnswerRequest;
import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.model.QuizResultResponse;
import com.example.quizapp.repository.QuizRepository;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class QuizService {


    private final QuizRepository repository;


    public QuizService(QuizRepository repository) {
        this.repository = repository;
    }


    public List<QuizQuestion> getQuestions() {
        return repository.findAllQuestions();
    }


    public QuizResultResponse submitQuiz(QuizAnswerRequest request) {
        int score = 0;
        int total = repository.countQuestions();


        for (var entry : request.getAnswers().entrySet()) {
            String correct = repository.findCorrectOption(entry.getKey());
            if (correct.equalsIgnoreCase(entry.getValue())) {
                score++;
            }
        }


        repository.saveResult(request.getUsername(), score);
        return new QuizResultResponse(score, total);
    }
}