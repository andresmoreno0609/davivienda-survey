package infrastructure.adapter;

import application.adapter.DeleteSurveyAdapter;
import application.usecase.DeleteSurveyUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DeleteSurveyAdapterImpl implements DeleteSurveyAdapter {

    @Inject DeleteSurveyUseCase useCase;

    @Override
    public void delete(Long id) {
        useCase.execute(id);
    }
}
