package application.usecase;

import infrastructure.persistence.repository.SurveyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.LinkedHashMap;
import java.util.Map;

@ApplicationScoped
public class ListSurveysUseCase {

    @Inject SurveyRepository surveyRepo;

    public Map<String, Object> execute(String q, int page, int size) {
        var query = (q == null || q.isBlank())
                ? surveyRepo.findAll()
                : surveyRepo.find("LOWER(title) LIKE ?1", "%" + q.toLowerCase() + "%");

        var paged = query.page(page, size);

        var items = paged.stream().map(s -> {
            var m = new LinkedHashMap<String, Object>();
            m.put("id", s.getId());
            m.put("title", s.getTitle());
            m.put("visibility", s.getVisibility());
            if (s.getAccessCode() != null && !s.getAccessCode().isBlank()) m.put("accessCode", s.getAccessCode());
            if (s.getInternalCode() != null && !s.getInternalCode().isBlank()) m.put("internalCode", s.getInternalCode());
            return m;
        }).toList();

        return Map.of(
                "page", page,
                "size", size,
                "total", query.count(),
                "items", items
        );
    }
}
