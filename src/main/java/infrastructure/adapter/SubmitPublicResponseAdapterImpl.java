package infrastructure.adapter;

import application.adapter.SubmitPublicResponseAdapter;
import application.dto.request.SubmitResponseRequest;
import application.dto.response.SubmitResponseResult;
import application.usecase.SubmitPublicResponseUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class SubmitPublicResponseAdapterImpl implements SubmitPublicResponseAdapter {

    @Inject SubmitPublicResponseUseCase useCase;

    @Override
    public SubmitResponseResult submit(Long surveyId, SubmitResponseRequest request) {
        return useCase.execute(surveyId, request);
    }
}
