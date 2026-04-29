/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import dao.LibroDao;
import modelo.Libro;
import java.util.List;

/**
 *
 * @author UMG
 */
public class LibroController {
    
    private final LibroDao dao = new LibroDao();
    
    
    public List<Libro> obtenerTodo(){
        return dao.obtenerTodos();
    }
    
    public void agregar(int id, String titulo, String autor, int year, int paginas, String genero, String editorial, String descripcion, String idioma, String estudiante, int stock){
       Libro lib = new Libro(id,titulo, autor, year, paginas, genero, editorial, descripcion, idioma, estudiante, stock);
       dao.agregar(lib);
    }
    
    public void modificar(int id, String titulo, String autor, int year, int paginas, String genero, String editorial, String descripcion, String idioma, String estudiante, int stock){
       Libro lib = new Libro(id, titulo, autor, year, paginas, genero, editorial, descripcion, idioma, estudiante, stock);
       dao.modificar(lib);
    }
    
    public void eliminar(int id, String titulo, String autor, int year, int paginas, String genero, String editorial, String descripcion, String idioma, String estudiante, int stock){
       Libro lib = new Libro(id, titulo, autor, id, id, genero, editorial, descripcion, idioma, estudiante, id);
       dao.modificar(lib);
    }
}
