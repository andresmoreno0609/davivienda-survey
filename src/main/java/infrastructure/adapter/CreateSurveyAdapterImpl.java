package infrastructure.adapter;

import application.adapter.CreateSurveyAdapter;
import application.dto.request.CreateSurveyRequest;
import application.dto.response.SurveyDetailResponse;
import application.usecase.CreateSurveyUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CreateSurveyAdapterImpl implements CreateSurveyAdapter {

    @Inject CreateSurveyUseCase useCase;

    @Override
    public SurveyDetailResponse create(CreateSurveyRequest request) {
        return useCase.execute(request);
    }
}
