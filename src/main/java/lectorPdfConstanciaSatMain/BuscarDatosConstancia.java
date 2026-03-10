package lectorPdfConstanciaSatMain;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.itextpdf.io.exceptions.IOException;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfPage;
import com.itextpdf.kernel.pdf.PdfReader;
import com.itextpdf.kernel.pdf.canvas.parser.PdfDocumentContentParser;
import com.itextpdf.kernel.pdf.canvas.parser.PdfTextExtractor;

public class BuscarDatosConstancia {

	private static List<File> pdfConInfo = new ArrayList<>();
	private static List<File> pdfSinInfo = new ArrayList<>();
	private static List<File> pdfComposSinLectura = new ArrayList<>();
	
	public static void LeerPdf(File archivo) throws FileNotFoundException, java.io.IOException {
		try (PdfReader reader = new PdfReader(archivo); PdfDocument pdfDoc = new PdfDocument(reader)) {
			// Solo primera página pero o  es recomendable , mejor  todas las paginas para que sea dinamica l a lectura en  n paginas
			StringBuilder textoPdf = new StringBuilder();
			for (int i = 1; i<= pdfDoc.getNumberOfPages();i++) {
				textoPdf.append(PdfTextExtractor.getTextFromPage(pdfDoc.getPage(i)));
				textoPdf.append("\n");
			}
			if (!textoPdf.toString().trim().isEmpty() && textoPdf != null) {		
				// agregamos los pdf con informacion  
				pdfConInfo.add(archivo); // guarda  l a direccion  dle  archivo que contiene la  información 
				ConstanciaSat datos = textoPdf.toString().contains("Nombre (s):") ? DatosConstanciFisica(textoPdf.toString()): mensajeNoEsConstancia(archivo);
			} else {  // agrega  los archivos  sin  información 
				pdfSinInfo.add(archivo); // guarda ka  ruta del  archivo 
				System.err.println(" ⚠️ --> PDF SIN  DATOS  PARA  LECTURA O  ARCHIVO  DAÑADO");
			}
			
			// Imprimir el objeto completo
//			System.out.println(textoPdf); // imprime todo lo que se puede leer del pdf
//			System.out.println(datoSat); // imprime solo los dotas solocitados
//			System.out.println(DatoNomina); // imprime solo los dotas solocitados
			
		} catch (IOException e) {
			System.err.println("❌ Error al leer " + archivo.getName() + ": " + e.getMessage());
		}
	} 
	
	public static ConstanciaSat localizarDatosConstanciaMoral(String txtPdf) {
		ConstanciaSat datosPdfSat = new ConstanciaSat();
//		datosPdfSat.setNombre(extraerDatos(txtPdf, "Denominación/Razón Social:"));
//		datosPdfSat.setRfc(extraerRfcCorrecto(txtPdf));
//		datosPdfSat.setTipoVialidad(extraerEntreEqtiquetas(txtPdf, "Nombre de Vialidad:", "Número Exterior:"));
//		datosPdfSat.setNumExterior(extraerDatos(txtPdf, "Número Exterior:"));
//		SalidaDeDatos.salidaDatosEmpresas(datosPdfSat);
		return datosPdfSat;
	}
	
	private static ConstanciaSat DatosConstanciFisica(String txtPdf) {
		ConstanciaSat datosPdf = new ConstanciaSat();	
		datosPdf.setRfc(extraerRfcCorrecto(txtPdf));
		datosPdf.setCurp(extraerDatos(txtPdf,"CURP:" ));
		datosPdf.setNombre(extraerDatos(txtPdf,"Nombre (s):"));
		datosPdf.setPaterno(extraerDatos(txtPdf,"Primer Apellido:"));
		datosPdf.setMaterno(extraerDatos(txtPdf,"Segundo Apellido:"));
		datosPdf.setCp(extraerEntreEqtiquetas(txtPdf, "Código Postal:","Tipo de Vialidad:"));
		datosPdf.setNomVialidad(extraerEntreEqtiquetas(txtPdf, "Nombre de Vialidad:","Número Exterior:"));
		datosPdf.setNumInterior(extraerEntreEqtiquetas(txtPdf, "Número Interior:", "Nombre de la Colonia:"));
		datosPdf.setLocalidad(extraerEntreEqtiquetas(txtPdf, "Nombre de la Localidad:", "Nombre del"));
		datosPdf.setTipoVialidad(extraerDatos(txtPdf,"Tipo de Vialidad:"));
		datosPdf.setNumExterior(extraerDatos(txtPdf,"Número Exterior:"));
		datosPdf.setColonia(extraerDatos(txtPdf,"Nombre de la Colonia:"));
		datosPdf.setMunicipio(extraerDatos(txtPdf,"Nombre del Municipio o Demarcación Territorial:"));
		
		datosPdf.setEntidadFederativa(extraerEntreEqtiquetas(txtPdf, "Nombre de la Entidad Federativa:","Entre Calle:"));
		datosPdf.setEntreCalle2(extraerEntreEqtiquetas(txtPdf, "Y Calle:","Correo Electrónico:"));
		datosPdf.setCelular(extraerEntreEqtiquetas(txtPdf, "Tel. Móvil Lada:","Número:"));
		datosPdf.setEdoDomicilio(extraerEntreEqtiquetas(txtPdf, "Estado del domicilio:","Estado del contribuyente en el domicilio:"));

		datosPdf.setEntreCalles1(extraerDatos(txtPdf,"Entre Calle:"));
		datosPdf.setEmail(extraerDatos(txtPdf,"Correo Electrónico:"));
		datosPdf.setEdoDomicilio(extraerDatos(txtPdf,"Número:"));
		datosPdf.setEdoContribuyenteDomicilio(extraerDatos(txtPdf,"Estado del contribuyente en el domicilio:"));

		datosPdf.setActividadEconomica(obtenerActivadadEconomica(txtPdf)); 
		datosPdf.setRegimenFiscal(obtenerRegimen(txtPdf)); 
		
		
	System.out.println(datosPdf);
	return  datosPdf;
}
	
public static String obtenerActivadadEconomica(String txtPdf) {
	String txt = extraerEntreEqtiquetas(txtPdf, "Fecha Fin","Regímenes:");
	String [] txt1 = txt.trim().split("\\s+");
	System.out.println(Arrays.toString(txt1));
	return txt1[1].toString();
}

public static String obtenerRegimen(String txtPdf) {
	String txt = extraerEntreEqtiquetas(txtPdf, "Régimen Fecha Inicio Fecha Fin","31/05/2017");
//	String [] txt1 = txt.trim().split("\\s+");
//	System.out.println(txt);
	return txt.toString();
}
	
	private static ConstanciaSat mensajeNoEsConstancia( File archivo) {
		System.err.println("Este Archivo No Es Cosntancia Fiscal" );
		return null;
	}

	public static String [] obtenYSeparaNombreDeApellidos (String txtPdf) {
		String nomCompleto = extraerEntreEqtiquetas(txtPdf, "NOMBRE:","CURP:");
//		System.out.println(Arrays.toString(nomComplet));
		
		 // 1) Normalizar y dividir por espacios
		String [] partes = nomCompleto.trim().split("\\s+"); // cualquier cantidad de espacios
	    // 3) Asignar apellidos y nombres
	    String apellidoPaterno = partes[0];
	    String apellidoMaterno = partes.length > 1 ? partes[1] : "";
	    StringBuilder nombres = new StringBuilder();
	    for (int i = 2; i < partes.length; i++) {
	        nombres.append(partes[i]).append(" ");
	    }
	    return new String []{ apellidoPaterno, apellidoMaterno,nombres.toString().trim()};
	}

	public static String extraerRfcCorrecto(String txtPdf) {
	        List<String> listRfcs = new ArrayList<>();

	        // Expresión regular para RFCs válidos
	        Pattern rfcPattern = Pattern.compile("\\b[A-Z]{4}\\d{6}[A-Z0-9]{3}\\b");
	        Matcher matcher = rfcPattern.matcher(txtPdf);

	        // Extraer todos los RFCs encontrados
	        while (matcher.find()) {
	            listRfcs.add(matcher.group());
	        }

	        // Mostrar los RFCs encontrados 
//	        for (String rfc : listRfcs) {
//	            System.out.println("RFC encontrado: " + rfc);
//	        }

	        // Si quieres devolver el RFC que coincide con el nombre, puedes agregar lógica aquí
	        return listRfcs.isEmpty() ? null : listRfcs.get(0); // o el que tú necesites
	    }
	

	public static ConstanciaSat localizarDatosConstanciaMoralt(String txtPdf) {
		ConstanciaSat datosPdfSat = new ConstanciaSat();
		datosPdfSat.setRfc(extraerDatos(txtPdf, "RFC"));
		datosPdfSat.setNombre(extraerDatos(txtPdf, "Nombre Comercial:"));
		datosPdfSat.setTipoVialidad(extraerEntreEqtiquetas(txtPdf, "Nombre de Vialidad:", "Número Exterior:"));
		datosPdfSat.setNumExterior(extraerDatos(txtPdf, "Número Exterior:"));
		SalidaDeDatos.salidaDatosEmpresas(datosPdfSat);

		return datosPdfSat;
	}

	public static String extraerDatos(String txtPdf, String etiqueta) {
		int index = txtPdf.indexOf(etiqueta);
		if (index != -1) {
			int inicio = index + etiqueta.length();
			int fin = txtPdf.indexOf("\n", inicio);
			if (fin == -1)
				fin = txtPdf.length();
			return txtPdf.substring(inicio, fin).trim();
		}
		return null;
	}

	public static String extraerEntreEqtiquetas(String texto, String etiquetaInicio, String etiquetaFin) {
		int inicioIndex = texto.indexOf(etiquetaInicio);
		if (inicioIndex != -1) {
			inicioIndex += etiquetaInicio.length();
			int finIndex = texto.indexOf(etiquetaFin, inicioIndex);
			if (finIndex == -1)
				finIndex = texto.length();
			return texto.substring(inicioIndex, finIndex).trim();
		}
		return "";
	}

}
