package recursos;

import java.util.List;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import modelo.entities.Persona;
import modelo.servicios.PersonaServicio;

@Path("/personas")
public class RecursoPersona {

	private PersonaServicio servicio = null;

	public RecursoPersona() {
		servicio = new PersonaServicio();
	}

	@GET
	@Path("/{cedula}")
	@Produces(MediaType.APPLICATION_JSON)
	public Persona buscar(@PathParam("cedula") String cedula) {
		return servicio.buscarPorCedula(cedula);
	}

	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	public void add(Persona p) {
		servicio.agregarCiudadano(p);
	}

	@PUT
	@Consumes(MediaType.APPLICATION_JSON)
	public void update(Persona p) {
		servicio.actualizarRegistro(p);
	}

	@DELETE
	@Path("/{id}")
	public void delete(@PathParam("id") int id) {
		servicio.darDeBaja(id);
	}

	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public List<Persona> todos(){
		return servicio.listar();
	}

}
