package infrastructure.rest;

import application.dto.QuestionDTO;
import application.dto.request.CreateQuestionRequest;
import application.dto.request.CreateSurveyRequest;
import application.dto.response.SurveyDetailResponse;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.*;

@Path("/api/v1/surveys")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SurveyResource {

    @Inject application.adapter.CreateSurveyAdapter createSurveyAdapter;
    @Inject application.adapter.UpdateSurveyAdapter updateSurveyAdapter;
    @Inject application.adapter.DeleteSurveyAdapter deleteSurveyAdapter;
    @Inject application.adapter.ListSurveysAdapter listSurveysAdapter;
    @Inject application.adapter.AddQuestionAdapter addQuestionAdapter;
    @Inject application.adapter.GetSurveyAdapter getSurveyAdapter;

    @POST
    public Response create(@Valid CreateSurveyRequest req){
        var result = createSurveyAdapter.create(req);
        return Response.created(URI.create("/api/v1/surveys/" + result.getId()))
                .entity(result)
                .build();
    }

    @PUT
    @Path("/{id}")
    public SurveyDetailResponse update(@PathParam("id") Long id, Map<String, Object> body) {
        return updateSurveyAdapter.update(id, body);
    }

    @DELETE
    @Path("/{id}")
    public jakarta.ws.rs.core.Response delete(@PathParam("id") Long id){
        deleteSurveyAdapter.delete(id);
        return jakarta.ws.rs.core.Response.noContent().build();
    }

    @GET
    public Map<String, Object> list(
            @QueryParam("q") String q,
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("20") int size
    ){
        return listSurveysAdapter.list(q, page, size);
    }

    @POST
    @Path("/{id}/questions")
    public QuestionDTO addQuestion(@PathParam("id") Long surveyId,
                                   @Valid CreateQuestionRequest qreq){
        return addQuestionAdapter.add(surveyId, qreq);
    }

    @GET
    @Path("/{id}")
    public application.dto.response.SurveyDetailResponse get(@PathParam("id") Long id){
        return getSurveyAdapter.get(id);
    }
}
