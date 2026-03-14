/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*URL DE CONSULTA ES https://practica-ii-carm.onrender.com/eventos*/

package Servicio;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class eventoService {
    private HttpClient evento;
    
    //Definimos la constante URL base
    private static final String URL_BASE = "https://practica-ii-carm.onrender.com/eventos";
    
    //Metodo de evento
    public eventoService(){
        evento = HttpClient.newHttpClient();
    }
    
    //Metodo GET
    public String obtenerEventos() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE)) 
                .GET()
                .build();
        HttpResponse<String> response = evento.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
    
    // GET EVENTO POR ID
    public String obtenerEventoPorId(int id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + "/" + id)) 
                .GET()
                .build();
        HttpResponse<String> response = evento.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    // POST CREAR EVENTO
    public String crearEvento(String json) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE)) 
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        HttpResponse<String> response = evento.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    // PUT ACTUALIZAR EVENTO
    public String actualizarEvento(int id, String json) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + "/" + id)) 
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();
        HttpResponse<String> response = evento.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    // DELETE ELIMINAR EVENTO
    public String eliminarEvento(int id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + "/" + id)) 
                .DELETE()
                .build();
        HttpResponse<String> response = evento.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }   
}