package application.adapter;

import application.dto.QuestionDTO;
import application.dto.request.CreateQuestionRequest;

public interface AddQuestionAdapter {
    QuestionDTO add(Long surveyId, CreateQuestionRequest request);
}
