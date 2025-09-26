package infrastructure.adapter;

import application.adapter.OpenPublicSurveyAdapter;
import application.dto.response.PublicSurveyResponse;
import application.usecase.OpenPublicSurveyUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class OpenPublicSurveyAdapterImpl implements OpenPublicSurveyAdapter {

    @Inject OpenPublicSurveyUseCase useCase;

    @Override
    public PublicSurveyResponse open(Long id) {
        return useCase.execute(id);
    }
}
