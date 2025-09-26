package infrastructure.adapter;

import application.adapter.GetSurveyAdapter;
import application.dto.response.SurveyDetailResponse;
import application.usecase.GetSurveyUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class GetSurveyAdapterImpl implements GetSurveyAdapter {

    @Inject GetSurveyUseCase useCase;

    @Override
    public SurveyDetailResponse get(Long id) {
        return useCase.execute(id);
    }
}

