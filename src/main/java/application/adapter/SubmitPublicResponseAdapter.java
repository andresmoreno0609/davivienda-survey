package application.adapter;

import application.dto.request.SubmitResponseRequest;
import application.dto.response.SubmitResponseResult;

public interface SubmitPublicResponseAdapter {
    SubmitResponseResult submit(Long surveyId, SubmitResponseRequest request);
}
