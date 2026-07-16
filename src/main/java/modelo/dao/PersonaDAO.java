package modelo.dao;

import java.util.List;
import modelo.entities.*;

public class PersonaDAO {
	
	private static List<Persona> personas;
	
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
		for (int i = 0; i < personas.size(); i++) {
			if(personas.get(i).getId() == id) {
				personas.remove(i);
			}
		}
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
		if(personas == null) {
			personas.add(new Persona(1, "Andres", "1600121515", 32));
			personas.add(new Persona(2, "Ruben",  "1500895623", 21));
		}

		return personas;
	}
}
