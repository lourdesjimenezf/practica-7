package es.upm.dit.aled.lab7;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/baja")
public class Baja extends HttpServlet{

    @Override
    public void init() {
    	if(getServletContext().getAttribute("repo") == null )
    		getServletContext().setAttribute("repo", new PacienteRepository(getServletContext()));
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	/* para que lea el contenido del fichero baja.html, y lo modifique para incluir dentro del desplegable 
	 * todos los pacientes registrados en el sistema, usando el DNI como valor (atributo value de la etiqueta input) 
	 * y el nombre junto con el apellido como el texto ( atributo name de la etiqueta input) que se muestra 
	 * en el desplegable del formulario.
	*/
	InputStream entrada = getServletContext().getResourceAsStream("/baja.html");
	InputStreamReader reader1 = new InputStreamReader(entrada);
	BufferedReader html = new BufferedReader(reader1);
	
	//guardo toda la pagina html en un string
	String pagina = "",linea;
	while((linea=html.readLine())!=null) {
		pagina+=linea;
	}
	
	PacienteRepository repo =(PacienteRepository)getServletContext().getAttribute("repo");
	String options = "";
	//Cojo cada paciente registrado y lo meto en option
	for(int i = 0; i<repo.getPacientes().size();i++) {
		Paciente paciente = repo.getPacientes().get(i);
		options += "<option value='"+paciente.getDni()+"'>"+paciente.getNombre()+" "+paciente.getApellido()+"</option>\n";
		
	}
	pagina = pagina.replace("<option></option>", options );
	
	response.setContentType("text/html");
	PrintWriter salida = response.getWriter();
	salida.println(pagina);
	salida.close();
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		/*
		 *  a)recupere el valor seleccionado por el usuario;
			b) compruebe si dicho paciente está almacenado;
			c) lo elimine si estaba almacenado;
			d) muestre de nuevo la página de baja con los datos actualizados y un mensaje 
				informando del resultado de la operación. El mensaje se mostrará en verde si 
				la operación tuvo éxito, y en rojo si se produjo algún error (Puede forzar errores 
				reenviando los datos de un paciente que acaba de eliminar mediante el refresco de la página).
		 */
		//Recupera valor seleccionado por el usuario
		String dni = request.getParameter("dni");
		
		InputStream entrada = getServletContext().getResourceAsStream("/baja.html");
		InputStreamReader reader = new InputStreamReader(entrada);
		BufferedReader html = new BufferedReader(reader);
		
		String pagina = "",linea;
		while((linea= html.readLine())!=null) {
			pagina+=linea;
		}
		
		PacienteRepository repo =(PacienteRepository)getServletContext().getAttribute("repo");
		
		//Comprueba si paciente esta almacenado
		if(repo.findByDni(dni)!=null){
			//elimina paciente almacenado
			repo.removePaciente(dni);
			pagina = pagina.replace("<h2></h2>", "<h2 style='color:green;'>El paciente se ha dado de baja</h2>");
		}
		else {
			pagina = pagina.replace("<h2></h2>", "<h2 style= 'color:red;'>Error:El paciente no estaba dado de alta</h2>");
		}
		
		//Cojo cada paciente registrado y lo meto en option
		String options = "";
		for(int i = 0; i<repo.getPacientes().size();i++) {
			Paciente paciente = repo.getPacientes().get(i);
			options += "<option value='"+paciente.getDni()+"'>"+paciente.getNombre()+" "+paciente.getApellido()+"</option>\n";
			
		}
		pagina = pagina.replace("<option></option>", options );
		
		response.setContentType("text/html");
		PrintWriter salida = response.getWriter();
		salida.println(pagina);
		salida.close();
	}
}















