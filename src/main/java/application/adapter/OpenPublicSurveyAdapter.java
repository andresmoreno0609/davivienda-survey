package application.adapter;

import application.dto.response.PublicSurveyResponse;

public interface OpenPublicSurveyAdapter {
    PublicSurveyResponse open(Long id);
}

