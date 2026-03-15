package EXAMEN2TRIMESTRE;

import java.util.Scanner;
	public class MainInventario {


			public static void main(String[] args) {
				Scanner sc = new Scanner(System.in);
				int salir = 0;

				Interfaz inter = new Interfaz();
				
				// cargar objetos al empezar el programa
				System.out.println(inter.cargar());
				do {
					
					System.out.println("--- GESTION DE TIENDA ---");
					System.out.println("1. Listar productos");
					System.out.println("2. Añadir productos");
					System.out.println("3. Actualizar Stock");
					System.out.println("4. Guardar y salir");
					System.out.println("Elige una opcion: ");
					int opcion = sc.nextInt();
					switch (opcion) {

					case 1 -> {
						inter.verProductos();
					}
					
					case 2 -> {
						inter.añadirProducto();
					}

					case 3 -> {
						inter.actualizarStock();
					}

					case 4 -> {
						System.out.println(inter.guardar());
						salir++;
					}
					}
				} while (salir == 0);
			}
	}


