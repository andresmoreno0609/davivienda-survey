package application.adapter;

import application.dto.response.SurveyDetailResponse;

public interface GetSurveyAdapter {
    SurveyDetailResponse get(Long id);
}

