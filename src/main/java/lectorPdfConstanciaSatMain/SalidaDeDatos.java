package lectorPdfConstanciaSatMain;


public class SalidaDeDatos {

	public static void salidaDatosEmpresas( ConstanciaSat datoSat){
		System.out.println("Razón Social : " + datoSat.getNombre());
		System.out.println("Rfc : " + datoSat.getRfc().toString());
		System.out.println("Nombre de la  Vialidad : " + datoSat.getTipoVialidad().toString());
		System.out.println("Número  Interior : " + datoSat.getNumExterior().toString());
		
	}
	public static void salidaDatosNomina(ConstanciaSat datos) {
		
		System.out.println(
		" Nombre : " + datos.getNombre() +
		"\n Apellido Paterno : " + datos.getPaterno() +
		"\n Apellido Materno  : " + datos.getMaterno() +
		"\n Rfc : " + datos.getRfc()+
		"\n Curp : " + datos.getCurp());
	}

}
