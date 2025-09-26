package infrastructure.adapter;

import application.adapter.ListSurveysAdapter;
import application.usecase.ListSurveysUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Map;

@ApplicationScoped
public class ListSurveysAdapterImpl implements ListSurveysAdapter {

    @Inject ListSurveysUseCase useCase;

    @Override
    public Map<String, Object> list(String q, int page, int size) {
        return useCase.execute(q, page, size);
    }
}
