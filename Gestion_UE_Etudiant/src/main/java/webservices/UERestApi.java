package webservices;
import entities.UniteEnseignement;
import metiers.UniteEnseignementBusiness;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
@Path("/ue")
public class UERestApi {
    public UniteEnseignementBusiness helper =
            new UniteEnseignementBusiness();
    //methode =>web service =>REST Api
    //URI
    //getALLUEs
    @GET
    @Path("/list")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getALL(){
        return Response
                .status(200)
                .entity(this.helper.getListeUE())
                .build();
    }
    @POST
    @Path("/add")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addUE(UniteEnseignement ue) {

        helper.addUniteEnseignement(ue);

        return Response.status(200)
                .entity("UE added successfully")
                .build();
    }
    @DELETE
    @Path("/delete/{id}")
    public Response deleteUE(@PathParam("id") int id){

        helper.deleteUniteEnseignement(id);

        return Response
                .status(200)
                .entity("UE deleted successfully")
                .build();
    }





}
