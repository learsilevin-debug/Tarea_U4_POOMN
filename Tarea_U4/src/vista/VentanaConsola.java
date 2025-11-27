package vista;

import java.util.List;
import java.util.Scanner;

import modelo.ContenidoAudiovisual;

public class VentanaConsola {
	private Scanner scanner;

	public VentanaConsola() {
		this.scanner = new Scanner(System.in);
	}

	public int mostrarMenu() {
		System.out.println("\n GESTION DE CONTENIDO AUDIOVISUAL ");
		System.out.println("1. Listar TODO el catalogo");
		System.out.println("2. Lista de Peliculas");
		System.out.println("3. Lista de Series");
		System.out.println("4. Lista de Documentales");
		System.out.println("5. Lista de Comerciales");
		System.out.println("6. Lista de TikToks");
		System.out.println("7. Salir");
		System.out.print("Seleccione una opcion: ");

		try {
			String input = scanner.nextLine();
			return Integer.parseInt(input);
		} catch (NumberFormatException e) {
			return -1;
		}
	}

	public void mostrarLista(List<? extends ContenidoAudiovisual> lista) {
		if (lista == null || lista.isEmpty()) {
			System.out.println(">> No hay contenidos para mostrar.");
			return;
		}
		System.out.println("--- RESULTADOS ---");
		for (ContenidoAudiovisual contenido : lista) {
			System.out.println(contenido.toString());
		}
	}

	public void mostrarMensaje(String mensaje) {
		System.out.println(">> " + mensaje);
	}
}