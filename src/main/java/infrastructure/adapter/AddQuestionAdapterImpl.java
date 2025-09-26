package infrastructure.adapter;

import application.adapter.AddQuestionAdapter;
import application.dto.QuestionDTO;
import application.dto.request.CreateQuestionRequest;
import application.usecase.AddQuestionUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AddQuestionAdapterImpl implements AddQuestionAdapter {

    @Inject AddQuestionUseCase useCase;

    @Override
    public QuestionDTO add(Long surveyId, CreateQuestionRequest request) {
        return useCase.execute(surveyId, request);
    }
}
