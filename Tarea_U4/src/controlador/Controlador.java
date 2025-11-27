
package controlador;

import modelo.*;
import datos.CargaDatos;
import vista.VentanaConsola;
import java.util.ArrayList;
import java.util.List;

public class Controlador {
	private VentanaConsola vista;
	private CargaDatos modeloDatos;
	private List<ContenidoAudiovisual> catalogoGeneral;

	public Controlador() {
		this.vista = new VentanaConsola();
		this.modeloDatos = new CargaDatos();
		this.catalogoGeneral = new ArrayList<>();

		cargarDatosIniciales();
	}

	private void cargarDatosIniciales() {
		// Cargamos los 5 tipos de contenido
		catalogoGeneral.addAll(modeloDatos.cargarPeliculas("peliculas.csv"));
		catalogoGeneral.addAll(modeloDatos.cargarSeries("series.csv"));
		catalogoGeneral.addAll(modeloDatos.cargarDocumentales("documentales.csv"));
		catalogoGeneral.addAll(modeloDatos.cargarComerciales("comerciales.csv"));
		catalogoGeneral.addAll(modeloDatos.cargarTikToks("tiktoks.csv")); 

		vista.mostrarMensaje("Datos cargados: " + catalogoGeneral.size() + " elementos totales.");
	}

	public void iniciar() {
		int opcion;
		do {
			opcion = vista.mostrarMenu();
			procesarOpcion(opcion);
		} while (opcion != 7); 
	}

	private void procesarOpcion(int opcion) {
		switch (opcion) {
		case 1:
			vista.mostrarLista(catalogoGeneral);
			break;
		case 2:
			vista.mostrarLista(filtrarPorTipo(Pelicula.class));
			break;
		case 3:
			vista.mostrarLista(filtrarPorTipo(SerieDeTV.class));
			break;
		case 4:
			vista.mostrarLista(filtrarPorTipo(Documental.class));
			break;
		case 5: 
			vista.mostrarLista(filtrarPorTipo(Comercial.class));
			break;
		case 6:
			vista.mostrarLista(filtrarPorTipo(VideoTikTok.class));
			break;
		case 7:
			vista.mostrarMensaje("Cerrando sistema...");
			break;
		default:
			vista.mostrarMensaje("Opción no válida.");
		}
	}

	private List<ContenidoAudiovisual> filtrarPorTipo(Class<?> tipoClase) {
		List<ContenidoAudiovisual> listaFiltrada = new ArrayList<>();
		for (ContenidoAudiovisual c : catalogoGeneral) {
			// isInstance verifica si el objeto pertenece a la clase solicitada
			if (tipoClase.isInstance(c)) {
				listaFiltrada.add(c);
			}
		}
		return listaFiltrada;
	}
}