package lectorPdfConstanciaSatMain;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class lectorMain {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		// ruta de donde esta el archivo de lectura
		File carpeta = new File("C:\\Users\\Usuario\\Desktop\\proyectos\\PDFSAT");
		if (carpeta.exists() && carpeta.isDirectory()) {
			File[] archivos = carpeta.listFiles((dir, name) -> name.toLowerCase().endsWith(".pdf"));
			if (archivos != null) {
				for (File archivo : archivos) {
					System.out.println("Leyendo : " + archivo.getName());
					BuscarDatosConstancia.LeerPdf(archivo);
					System.out.println(archivo);
					System.out.println("---------------------------------------------------");
				}
			} else {
				System.out.println("No se encontraron archivos PDF en la carpeta ");
			}
		} else  {
            System.out.println("La ruta especificada no es una carpeta válida.");
		}
	}
}
