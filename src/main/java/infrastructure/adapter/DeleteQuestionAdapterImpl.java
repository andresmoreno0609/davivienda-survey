package infrastructure.adapter;

import application.adapter.DeleteQuestionAdapter;
import application.usecase.DeleteQuestionUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DeleteQuestionAdapterImpl implements DeleteQuestionAdapter {

    @Inject DeleteQuestionUseCase useCase;

    @Override
    public void delete(Long questionId) {
        useCase.execute(questionId);
    }
}
