package infrastructure.rest;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/v1/questions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class QuestionAdminResource {

    @Inject application.adapter.DeleteQuestionAdapter deleteQuestionAdapter;

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id){
        deleteQuestionAdapter.delete(id);
        return Response.noContent().build();
    }
}
