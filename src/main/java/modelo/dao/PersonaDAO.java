package modelo.dao;

import java.util.ArrayList;
import java.util.List;
import modelo.entities.*;

public class PersonaDAO {

	private static List<Persona> personas = new ArrayList<>();

	public void create(Persona p) {
		personas.add(p);
	}
	
	public void update(Persona p) {
		for (int i = 0; i < personas.size(); i++) {

			if(personas.get(i).getId() == p.getId()) {
				personas.get(i).setCedula(p.getCedula());
				personas.get(i).setNombre(p.getCedula());
				personas.get(i).setEdad(p.getEdad());
			}
		}

	}
	
	public void delete(int id) {
		personas.removeIf(p -> p != null && p.getId() != null && p.getId() == id);
	}
	
	public Persona getByCedula(String cedula) {

		for (Persona persona : personas) {
			if(persona.getCedula().equals(cedula)) {
				return persona;
			}
		}
		return null;
	}
	
	public List<Persona> getAll(){
		if(personas.isEmpty()) {
			personas.add(new Persona(1, "Alisson", "1600864845", 21));
			personas.add(new Persona(2, "Ernesto", "1600217143", 53));
		}

		return personas;
	}
}
