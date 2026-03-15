package EXAMEN2TRIMESTRE;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Interfaz {

	Scanner sc = new Scanner(System.in);
	List<Producto> productos;

	public Interfaz() {
		this.productos = new ArrayList<>();
	}

	public void añadirProducto() {
		try {
			System.out.println("Pon un id al producto: ");
			int id = sc.nextInt();
			sc.nextLine();
			System.out.println("Ponle un nombre: ");
			String nombre = sc.nextLine();
			
			System.out.println("Ponle un precio:");
			Double precio = sc.nextDouble();
			System.out.println("Ponle un stock inicial:");
			int stock = sc.nextInt();
			this.productos.add(new Producto(id, nombre, precio, stock));
		} catch (InputMismatchException e) {
			sc.nextLine();
			System.out.println("Error, introduce un numero");
		}
	}

	public void verProductos() {
		System.out.println("Estos son los productos activos: ");
		for (Producto p : productos) {
			System.out.println(p);
		}
	}

	public void actualizarStock() {
		for (Producto pr : productos) {
			System.out.println("ID: " + pr.getId() + "Nombre del producto: " + pr.getNombre() + " Precio: " + pr.getPrecio()
					+ " Stock disponible: " + pr.getStock());
		}
		System.out.println("De que producto quieres modificar el stock?");
		System.out.println("Introduce el id del producto: ");
		int idCambiar = sc.nextInt();
		for (Producto p : productos) {
			if (p.getId() == idCambiar) {
				System.out.println("¿Quieres sumar o restar cantidad: ");
				System.out.println("1. Sumar      2. Restar");
				try {
					int decision = sc.nextInt();
					switch (decision) {
					case 1 -> {
						System.out.println("¿Que cantidad?");
						int stockSumar = sc.nextInt();
						p.sumarStock(stockSumar);
					}

					case 2 -> {
						System.out.println("¿Que cantidad?");
						int stockRestar = sc.nextInt();
						p.restarStock(stockRestar);
					}
					}

				} catch (InputMismatchException e) {
					sc.nextLine();
					System.out.println("Error, introduce un numero");
				}
			}
		}
	}

	public String guardar() {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter("productos.csv"))) {
			for (Producto p : productos) {
				String linea = p.getId() + ";" + p.getNombre() + ";" + p.getPrecio() + ";" + p.getStock();
				bw.write(linea);
				bw.newLine();
			}
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
		return "Productos guardados!";
	}

	public String cargar() {
		try (BufferedReader br = new BufferedReader(new FileReader("productos.csv"))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				try {
	                String[] partes = linea.split(";");
	                int idAñadir = Integer.parseInt(partes[0]);
	                String nombreAñadir = partes[1];
	                Double precioAñadir = Double.parseDouble(partes[2]);
	                int stockAñadir = Integer.parseInt(partes[3]);

	                this.productos.add(new Producto(idAñadir, nombreAñadir, precioAñadir, stockAñadir));
	            } catch (NumberFormatException e) {
	                System.out.println("Error: Hay algun fallo en el archivo.");
	            }
			}
		} catch (IOException e) {
			System.out.println("Error: No se puede leer el archivo.");
		}
		return "Bienvenido, productos cargados";
	}

}
