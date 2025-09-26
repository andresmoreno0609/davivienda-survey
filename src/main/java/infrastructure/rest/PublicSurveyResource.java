package infrastructure.rest;

import application.dto.request.SubmitResponseRequest;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;

@Path("/public/surveys")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PublicSurveyResource {

    @Inject application.adapter.OpenPublicSurveyAdapter openPublicSurveyAdapter;
    @Inject application.adapter.SubmitPublicResponseAdapter submitPublicResponseAdapter;

    @GET
    @Path("/{id}")
    public application.dto.response.PublicSurveyResponse open(@PathParam("id") Long id){
        return openPublicSurveyAdapter.open(id);
    }

    @POST
    @Path("/{id}/responses")
    public Response submit(@PathParam("id") Long surveyId, @Valid SubmitResponseRequest req){
        var result = submitPublicResponseAdapter.submit(surveyId, req);
        return Response.created(URI.create("/public/surveys/" + surveyId + "/responses/" + result.getResponseId()))
                .entity(result)
                .build();
    }
}
