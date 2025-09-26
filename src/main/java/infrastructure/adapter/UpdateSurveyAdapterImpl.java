package infrastructure.adapter;

import application.adapter.UpdateSurveyAdapter;
import application.dto.response.SurveyDetailResponse;
import application.usecase.UpdateSurveyUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Map;

@ApplicationScoped
public class UpdateSurveyAdapterImpl implements UpdateSurveyAdapter {

    @Inject UpdateSurveyUseCase useCase;

    @Override
    public SurveyDetailResponse update(Long id, Map<String, Object> body) {
        return useCase.execute(id, body);
    }
}
