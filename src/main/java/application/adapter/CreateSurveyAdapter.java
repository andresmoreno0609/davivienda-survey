package application.adapter;


import application.dto.request.CreateSurveyRequest;
import application.dto.response.SurveyDetailResponse;

public interface CreateSurveyAdapter {
    SurveyDetailResponse create(CreateSurveyRequest request);
}