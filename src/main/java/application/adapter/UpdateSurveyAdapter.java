package application.adapter;

import application.dto.response.SurveyDetailResponse;
import java.util.Map;

public interface UpdateSurveyAdapter {
    SurveyDetailResponse update(Long id, Map<String, Object> body);
}

