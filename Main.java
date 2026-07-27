package paq;

import java.util.*;

public class Main {

	static Scanner scLine = new Scanner(System.in);
	static Scanner scInt = new Scanner(System.in);
	static Scanner scBoolean = new Scanner(System.in);

	static Alumno a1 = new Alumno(1, "Ana Pérez", "1ºDAM");
	static Alumno a2 = new Alumno(2, "Luis Solís", "1ºDAM");
	static Alumno a3 = new Alumno(3, "Marta Ruiz", "1ºDAM");
	static Alumno a4 = new Alumno(4, "Javier Ortega", "1ºDAW");
	static Alumno a5 = new Alumno(5, "Lucía Sánchez", "1ºDAW");
	static Alumno a6 = new Alumno(6, "Carlos Martín", "1ºDAW");

	static ArrayList<Alumno> partes = new ArrayList();
	static Set<Alumno> censo = new HashSet();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		partes.add(a1);
		partes.add(a2);
		partes.add(a3);
		partes.add(a4);
		partes.add(a5);
		partes.add(a1);

		censo.add(a1);
		censo.add(a2);
		censo.add(a3);
		censo.add(a4);
		censo.add(a5);
		censo.add(a6);

		boolean salir = false;
		do {
			System.out.println("\n---MENÚ DEL PROGRAMA---");
			System.out.println("1.-Mostrar censo de alumno");
			System.out.println("2.-Mostrar registro de partes");
			System.out.println("3.-Añadir alumno al censo");
			System.out.println("4.-Eliminar alumno del censo por ID");
			System.out.println("5.-Poner parte a un alumno buscándolo por ID");
			System.out.println("6.-Mostrar número de alumnos en el censo");
			System.out.println("7.-Mostrar número total de partes registrados");
			System.out.println("8.-Buscar datos alumno por ID y mostrar cuántas partes tiene");
			System.out.println("9.-Salir");
			System.out.println("Elige una opción: ");
			int opcion = scInt.nextInt();

			switch (opcion) {

			case 1:
				mostrarCenso();
				break;

			case 2:
				mostrarRegistro();
				break;

			case 3:
				alumnoNuevo();
				break;

			case 4:
				eliminarAlumno();
				break;

			case 5:
				parte();
				break;

			case 6:
				mostrarNumero();
				break;

			case 7:
				mostrarTotal();
				break;

			case 8:
				buscarDatos();
				break;

			case 9:
				System.out.println("Saliendo del programa...");
				salir = true;
				break;

			}
		} while (!salir);

	}

	private static void buscarDatos() {
		// TODO Auto-generated method stub
		System.out.println("---BUSCAR DATOS DE UN ALUMNO---");
		System.out.print("ID del alumno a buscar: ");
		int id = scInt.nextInt();

		Alumno busqueda = null;
		for (Alumno a : censo) {
			if (a.getId() == id) {
				busqueda = a;
				break;
			}
		}

		if (busqueda != null) {
			int contador = 0;
			for (Alumno a : partes) {
				if (a.equals(busqueda)) {
					contador++;
				}
			}
			System.out.println(busqueda);
			System.out.println("Nombre: " + busqueda.getNombre() + ", curso: " + busqueda.getCurso()
					+ ", número de partes: " + contador);
		} else {
			System.out.println("Alumno no encontrado.");
		}
		System.out.println("\nPulsa ENTER para volver al menú");
		scLine.nextLine();

	}

	private static void mostrarTotal() {
		// TODO Auto-generated method stub
		System.out.println("---PARTES REGISTRADOS");
		System.out.println("Número total de partes registrados " + partes.size());
		System.out.println("\nPulsa ENTER para volver al menú");
		scLine.nextLine();
	}

	private static void mostrarNumero() {
		// TODO Auto-generated method stub
		System.out.println("---MOSTRAR NÚMERO DE ALUMNOS EN EL CENSO---");
		System.out.println("Número de alumnos en el censo " + censo.size());
		System.out.println("\nPulsa ENTER para volver al menú");
		scLine.nextLine();
	}

	private static void parte() {
		// TODO Auto-generated method stub
		System.out.println("---PONER PARTE---");
		System.out.println("Dime el ID del alumno a poner parte: ");
		int ide = scInt.nextInt();

		Alumno encontrado = null;
		for (Alumno a : censo) {
			if (a.getId() == ide) {
				encontrado = a;
				break;
			}
		}

		if (encontrado != null) {
			partes.add(encontrado);
			System.out.println("Parte añadido.");
		} else {

			System.out.println("En el conjunto no hay ningún alumno con ese id");
		}
		System.out.println("\nPulsa ENTER para volver al menú");
		scLine.nextLine();
	}

	private static void eliminarAlumno() {
		// TODO Auto-generated method stub
		System.out.println("---ELIMINAR ALUMNO DEL CENSO---");
		System.out.println("¿Qué alumno borro del censo?");
		int numero = scInt.nextInt();

		Alumno eliminar = null;
		for (Alumno a : censo) {
			if (a.getId() == numero) {
				eliminar = a;
				break;
			}
		}

		if (eliminar != null) {
			censo.remove(eliminar);
			for (int i = partes.size() - 1; i >= 0; i--) {
				if (partes.get(i).equals(eliminar)) {
					partes.remove(i);
				}
			}
			System.out.println("Alumno eliminado del censo.");
		} else {
			System.out.println("Alumno no encontrado.");
		}

		System.out.println("\nPulsa ENTER para volver al menú");
		scLine.nextLine();
	}

	private static void alumnoNuevo() {
		// TODO Auto-generated method stub
		System.out.println("---AÑADIR ALUMNO AL CENSO---");
		System.out.println("ID: ");
		int id = scInt.nextInt();
		System.out.println("Nombre: ");
		String nom = scLine.nextLine();
		System.out.println("Curso: ");
		String curso = scLine.nextLine();

		Alumno introducido = new Alumno(id, nom, curso);
		censo.add(introducido);

		System.out.println("\nAlumno añadido. Pulsa ENTER para volver al menú");
		scLine.nextLine();
	}

	private static void mostrarRegistro() {
		// TODO Auto-generated method stub
		System.out.println("---REGISTRO DE PARTES---");
		for (int i = 0; i < partes.size(); i++) {
			System.out.println((i + 1) + "." + partes.get(i));
		}

		System.out.println("\nPulsa ENTER para volver al menú");
		scLine.nextLine();
	}

	private static void mostrarCenso() {
		// TODO Auto-generated method stub
		System.out.println("---CENSO DE ALUMNOS---");
		for (Alumno a : censo) {
			System.out.println(a);
		}
		System.out.println("\nPulsa ENTER para volver al menú");
		scLine.nextLine();
	}

}
