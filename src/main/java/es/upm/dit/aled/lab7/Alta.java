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



/**
 * Servlet implementation class Alta
 */
@WebServlet("/alta")
public class Alta extends HttpServlet {

    @Override
    public void init() {
    	if(getServletContext().getAttribute("repo") == null )
    		getServletContext().setAttribute("repo", new PacienteRepository(getServletContext()));
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    //Recupera un stream al fichero
		InputStream file = getServletContext().getResourceAsStream("/alta.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		
		//Guarda el contenido del fichero en un String
		String pagina = "", linea;
		while((linea = html.readLine()) != null)
			pagina += linea;

		//Devuelve una respuesta al cliente
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(pagina);
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//Recupero parámetros
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");
		String dni = request.getParameter("dni");
		
		//Convierto bytes en flujo de texto
		InputStream entrada = getServletContext().getResourceAsStream("/alta.html");
		InputStreamReader reader1 = new InputStreamReader(entrada);
		BufferedReader html = new BufferedReader(reader1);
		
		//guardo toda la pagina html en un string
		String pagina = "",linea;
		while((linea=html.readLine())!=null) {
			pagina+=linea;
		}
		
		PacienteRepository repo =(PacienteRepository)getServletContext().getAttribute("repo");
		
		//si hay un paciente guardado
		if (repo.findByDni(dni)!=null) {
			pagina = pagina.replace("<h2></h2>"," <h2>Error: el paciente ya está registrado</h2>");
			
		}
		else {
			Paciente paciente = new Paciente(nombre, apellido, dni);
			repo.addPaciente(paciente);
			pagina = pagina.replace("<h2></h2>"," <h2>El paciente se acaba de registrar</h2>");
		}
		
		response.setContentType("text/html");
		PrintWriter salida = response.getWriter();
		salida.println(pagina);
		salida.close();
		
	}
}



















