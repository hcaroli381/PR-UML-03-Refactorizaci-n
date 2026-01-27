package agenda.dominio;

import java.util.List;

/**
 * Clase de la capa de aplicación que gestiona las acciones de la Agenda desde
 * consola.
 */
public class GestorAgenda {
	private Consola consola;
	private Agenda agenda;

	/**
	 * Crea un gestor de agenda que utilizará una consola para interactuar con el
	 * usuario y una agenda para realizar las operaciones del dominio.
	 *
	 * @param consola Consola utilizada para leer y escribir información.
	 * @param agenda  Agenda sobre la que se realizan las operaciones.
	 */

	public GestorAgenda(Agenda agenda, Consola consola) {
		this.consola = consola;
		this.agenda = agenda;
	}

	/**
	 * Solicita al usuario los datos de un nuevo contacto, lo crea en la agenda y
	 * permite definir su dirección y sus teléfonos.
	 */
	public void agregarContacto(Consola consola, Agenda agenda) {
		String nombre = consola.leerTextoNoVacio("Nombre : ");
		String apellidos = consola.leerTextoNoVacio("Apellidos : ");
		String email = consola.leerTextoNoVacio("Email : ");

		Contacto contactoNuevo = agenda.crearContacto(nombre, apellidos, email);

		crearDireccion(contactoNuevo);
		crearTelefonos(contactoNuevo);

	}

	/**
	 * Pide al usuario los datos de una dirección y la asigna al contacto indicado.
	 *
	 * @param contacto Contacto al que se le asignará la dirección.
	 */
	public void crearDireccion(Contacto contacto) {
		TipoVia tipo;
		int numero;
		String bloque, escalera, portal, letra;
		tipo = elegirTipoVia();

		numero = consola.leerEntero("Introduce el numero :\n");
		bloque = consola.leerTexto("Introduce el bloque :\n");
		escalera = consola.leerTexto("Introduce el escalera  :\n");
		portal = consola.leerTexto("Introduce el portal :\n");
		letra = consola.leerTexto("Introduce la letra :");

		contacto.definirDireccion(tipo, numero, bloque, escalera, portal, letra);

	}

	/**
	 * Pregunta cuántos teléfonos se desean añadir y solicita sus datos uno a uno,
	 * agregándolos al contacto indicado.
	 *
	 * @param contacto Contacto al que se le añadirán los teléfonos.
	 */
	public void crearTelefonos(Contacto contacto) {
		TipoTelefono tipo;
		String numero;
		int iteraciones = consola.leerEnteroRango("Cuantos numeros quieres agregar??", 1, 5);

		for (int i = 0; i < iteraciones; i++) {
			tipo = elegirTipoTelefono();
			numero = consola.leerTextoNoVacio("Introduce el numero de telefono");
			Telefono nuevoTelefono = new Telefono(numero, tipo);
			contacto.agregarTelefono(nuevoTelefono);
		}

	}

	/**
	 * Muestra por consola todos los contactos de la agenda. Si la agenda está
	 * vacía, muestra un mensaje informativo.
	 */
	public void listarContactos() {
		List<Contacto> lista = agenda.listarContactos();

		if (lista.isEmpty()) {
			consola.escribirLinea("La lista está vacía");
		} else {
			for (int i = 0; i < lista.size(); i++) {
				consola.escribirLinea(lista.get(i).toString());
			}
		}
	}

	/**
	 * Solicita un texto de búsqueda y muestra los contactos cuyo nombre o apellidos
	 * coincidan con el texto indicado.
	 */
	public void buscarContactos() {
		String sb = consola.leerTexto("Buscar :");
		List<Contacto> encontrados = agenda.buscarPorNombre(sb);

		if (encontrados.isEmpty()) {
			consola.escribirLinea("La lista está vacía");
		} else {
			consola.escribirLinea("Resultados : ");
			for (int i = 0; i < encontrados.size(); i++) {
				consola.escribirLinea(encontrados.get(i).toString());
			}
		}

	}

	/**
	 * Solicita el ID de un contacto y, si existe, lo elimina de la agenda. Muestra
	 * por consola si la operación ha tenido éxito o no.
	 */
	public void borrarContacto() {
		int id = consola.leerEntero("Introduce un id al eliminar");
		Contacto contacto = agenda.obtenerPorId(id);

		if (contacto == null) {
			consola.escribirLinea("No hay contacto con ese id");
		} else {
			agenda.eliminarContactoPorId(id);

		}
	}

	/**
	 * Solicita el ID de un contacto y añade un nuevo teléfono si el contacto
	 * existe. Si no existe, muestra un mensaje informativo.
	 */
	public void agregarTelefono() {
		int id = consola.leerEntero("Introduce un id al que añadirle un telefono");
		Contacto contacto = agenda.obtenerPorId(id);
		if (contacto == null) {
			consola.escribirLinea("No hay contacto con ese id");
		} else {
			this.crearTelefonos(contacto);

		}
	}

	/**
	 * Muestra por consola las opciones disponibles de {@link TipoVia} y devuelve el
	 * tipo elegido.
	 *
	 * @return Tipo de vía seleccionado por el usuario.
	 */
	public TipoVia elegirTipoVia() {
		int opcion;
		TipoVia eleccion;
		consola.escribirLinea("Selecciona el tipo de via :");
		consola.escribirLinea("1. CALLE :");
		consola.escribirLinea("2. AVENIDA :");
		consola.escribirLinea("3. PLAZA :");
		consola.escribirLinea("4. CARRETERA :");

		opcion = consola.leerEnteroRango("Elige una opcion", 1, 4);

		eleccion = switch (opcion) {
		case 1 -> TipoVia.CALLE;
		case 2 -> TipoVia.AVENIDA;
		case 3 -> TipoVia.PLAZA;
		case 4 -> TipoVia.CARRETERA;
		default -> TipoVia.CALLE;
		};
		return eleccion;
	}

	/**
	 * Muestra por consola las opciones disponibles de {@link TipoTelefono} y
	 * devuelve el tipo elegido.
	 *
	 * @return Tipo de teléfono seleccionado por el usuario.
	 */
	public TipoTelefono elegirTipoTelefono() {
		int opcion;
		TipoTelefono eleccion;

		consola.escribirLinea("Selecciona el tipo de telefono :");
		consola.escribirLinea("1. CASA :");
		consola.escribirLinea("2. TRABAJO :");
		consola.escribirLinea("3. PERSONAL :");
		consola.escribirLinea("4. MOVIL :");
		consola.escribirLinea("5. OTRO :");

		opcion = consola.leerEnteroRango("Elige una opcion", 1, 4);

		eleccion = switch (opcion) {
		case 1 -> TipoTelefono.CASA;
		case 2 -> TipoTelefono.TRABAJO;
		case 3 -> TipoTelefono.PERSONAL;
		case 4 -> TipoTelefono.MOVIL;
		case 5 -> TipoTelefono.OTRO;
		default -> TipoTelefono.OTRO;
		};
		return eleccion;

	}
}
