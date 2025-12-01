package com.romilia.peliculasYdirectores.controladores;

import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class ControladorPeliculas {

    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    // Constructor
    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");	
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");		
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");	
        listaPeliculas.put("Big Hero 6", "Don Hall");
    }

    // Método para obtener la lista de todas las películas
    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas(){
        String str = "";
        for(String pelicula : listaPeliculas.keySet()){
            String director = listaPeliculas.get(pelicula);
            str += "Pelicula: " + pelicula + " - Director: " + director +"<br>";
        }
        return str;
    }

    // Método para obtener información de una película específica
    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculas(@PathVariable("nombre") String nombre){
        for(String pelicula : listaPeliculas.keySet()){
            if (pelicula.equalsIgnoreCase(nombre)) {
                String director = listaPeliculas.get(pelicula);
                return "Pelicula: " + pelicula + " - Director: " + director;
            }
        }
        return "La pelicula no se encuentra en nuestra lista";
    }

    // Método que retorna la lista de peliculas por director
    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable("nombre") String nombre){
        String str = "";
        boolean encontrado = false;
        
        for(String pelicula : listaPeliculas.keySet()){
            String director = listaPeliculas.get(pelicula);

            if (director.equalsIgnoreCase(nombre)) {
                str += pelicula + "<br>";
                encontrado = true;
            }
        }

        if(encontrado==false){
            return "No contamos con películas con ese director en nuestra lista.";
        }
        
        return "Peliculas de " + nombre +": <br>" + str; 
    }

}
