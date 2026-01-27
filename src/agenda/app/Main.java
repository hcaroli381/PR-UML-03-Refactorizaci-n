package agenda.app;

import agenda.dominio.Agenda;
import agenda.dominio.Consola;
import agenda.dominio.GestorAgenda;
import agenda.dominio.Menu;

public class Main {

	public static void main(String[] args) {
		Consola console1 = new Consola();
		Menu menu1 = new Menu(console1);
		Agenda agenda1 = new Agenda();
		GestorAgenda gestor1 = new GestorAgenda(agenda1, console1);
		int opcion = 0;

		// TODO: Declarar una variable opcion
		do {
			menu1.mostrar();
			opcion = menu1.leerOpcion();
			if (opcion == 1) {
				gestor1.agregarContacto(console1, agenda1);
			}
			if (opcion == 2) {
				agenda1.listarContactos();
			}
			if (opcion == 3) {
				gestor1.buscarContactos();
			}
			if (opcion == 4) {
				gestor1.borrarContacto();
			}
			if (opcion == 5) {
				gestor1.agregarTelefono();
			} else {
				console1.escribirLinea("Saliendo...");
			}
		} while (opcion != 0);
		// TODO: Realizar un bucle do-while para gestionar el menú de la aplicación (6
		// opciones, 0 para Salir)
		// Utilizad los métodos de las instancias que habéis generado previamente y la
		// variable opcion

		// TODO: Cerrar el recurso Scanner asociado a la entrada estándar (ver métodos
		// de la clase Consola).
	}
}
