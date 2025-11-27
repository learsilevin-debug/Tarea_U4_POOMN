package datos;

import modelo.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CargaDatos {

	// 1. Cargar Peliculas 
	public List<Pelicula> cargarPeliculas(String rutaArchivo) {
		List<Pelicula> lista = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				String[] datos = linea.split(",");
				if (datos.length < 4)
					continue;

				String titulo = datos[0].trim();
				int duracion = Integer.parseInt(datos[1].trim());
				String genero = datos[2].trim();
				String estudio = datos[3].trim();

				List<Actor> elenco = new ArrayList<>();
				if (datos.length > 4) {
					String[] datosActores = datos[4].split(";");
					for (String actorStr : datosActores) {
						String[] infoActor = actorStr.split("-");
						if (infoActor.length == 2) {
							elenco.add(new Actor(infoActor[0], Integer.parseInt(infoActor[1])));
						}
					}
				}
				lista.add(new Pelicula(titulo, duracion, genero, estudio, elenco));
			}
		} catch (IOException | NumberFormatException e) {
			System.err.println("Error al leer películas: " + e.getMessage());
		}
		return lista;
	}

	// 2. Cargar Series
	public List<SerieDeTV> cargarSeries(String rutaArchivo) {
		List<SerieDeTV> lista = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				String[] datos = linea.split(",");
				if (datos.length < 4)
					continue;

				String titulo = datos[0].trim();
				int duracion = Integer.parseInt(datos[1].trim());
				String genero = datos[2].trim();
				int numTemporadas = Integer.parseInt(datos[3].trim());

				List<Temporada> temporadas = new ArrayList<>();
				if (datos.length > 4) {
					String[] datosTemps = datos[4].split(";");
					for (String tempStr : datosTemps) {
						String[] infoTemp = tempStr.split("-");
						if (infoTemp.length == 2) {
							temporadas.add(new Temporada(Integer.parseInt(infoTemp[0]), Integer.parseInt(infoTemp[1])));
						}
					}
				}
				lista.add(new SerieDeTV(titulo, duracion, genero, numTemporadas, temporadas));
			}
		} catch (IOException | NumberFormatException e) {
			System.err.println("Error al leer series: " + e.getMessage());
		}
		return lista;
	}

	// 3. Cargar Documentales
	public List<Documental> cargarDocumentales(String rutaArchivo) {
		List<Documental> lista = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				String[] datos = linea.split(",");
				if (datos.length < 4)
					continue;

				String titulo = datos[0].trim();
				int duracion = Integer.parseInt(datos[1].trim());
				String genero = datos[2].trim();
				String tema = datos[3].trim();

				List<Investigador> investigadores = new ArrayList<>();
				if (datos.length > 4) {
					String[] datosInv = datos[4].split(";");
					for (String invStr : datosInv) {
						String[] infoInv = invStr.split("-");
						if (infoInv.length == 2) {
							investigadores.add(new Investigador(infoInv[0], infoInv[1]));
						}
					}
				}
				lista.add(new Documental(titulo, duracion, genero, tema, investigadores));
			}
		} catch (IOException | NumberFormatException e) {
			System.err.println("Error al leer documentales: " + e.getMessage());
		}
		return lista;
	}

	// 4. Cargar Comerciales
	public List<Comercial> cargarComerciales(String rutaArchivo) {
		List<Comercial> lista = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				String[] datos = linea.split(",");
				if (datos.length < 5)
					continue;
				lista.add(new Comercial(datos[0], Integer.parseInt(datos[1].trim()), datos[2], datos[3], datos[4]));
			}
		} catch (IOException | NumberFormatException e) {
			System.err.println("Error al leer comerciales: " + e.getMessage());
		}
		return lista;
	}

	// 5. Cargar TikToks
	public List<VideoTikTok> cargarTikToks(String rutaArchivo) {
		List<VideoTikTok> lista = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				String[] datos = linea.split(",");
				if (datos.length < 4)
					continue;
				lista.add(new VideoTikTok(datos[0], Integer.parseInt(datos[1].trim()), datos[2], datos[3]));
			}
		} catch (IOException | NumberFormatException e) {
			System.err.println("Error al leer TikToks: " + e.getMessage());
		}
		return lista;
	}
}