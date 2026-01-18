package repository;


import com.example.quizapp.model.QuizQuestion;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import java.util.List;


@Repository
public class QuizRepository {


    private final JdbcTemplate jdbcTemplate;


    public QuizRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public List<QuizQuestion> findAllQuestions() {
        String sql = "SELECT id, question, option_a, option_b, option_c, option_d FROM quiz_question";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            QuizQuestion q = new QuizQuestion();
            q.setId(rs.getInt("id"));
            q.setQuestion(rs.getString("question"));
            q.setOptionA(rs.getString("option_a"));
            q.setOptionB(rs.getString("option_b"));
            q.setOptionC(rs.getString("option_c"));
            q.setOptionD(rs.getString("option_d"));
            return q;
        });
    }


    public String findCorrectOption(int questionId) {
        return jdbcTemplate.queryForObject(
                "SELECT correct_option FROM quiz_question WHERE id = ?",
                String.class,
                questionId
        );
    }


    public int countQuestions() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM quiz_question", Integer.class);
    }


    public void saveResult(String username, int score) {
        jdbcTemplate.update(
                "INSERT INTO quiz_result(username, score) VALUES (?, ?)",
                username, score
        );
    }
}