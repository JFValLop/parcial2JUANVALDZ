/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import conexion.CreateConnection;
import modelo.Libro;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;


/**
 *
 * @author UMG
 */
public class LibroDao {
    
    private final CreateConnection connFactory = new CreateConnection();
    
    public List<Libro> obtenerTodos(){
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libro";
        
        try(Connection conn = connFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            
            while(rs.next()){
                lista.add(new Libro(rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("year"),
                        rs.getInt("paginas"),
                        rs.getString("genero"),
                        rs.getString("editorial"),
                        rs.getString("descripcion"),
                        rs.getString("idioma"),
                        rs.getString("estudiante"),
                        rs.getInt("stock")));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return lista;
    }
    
    public boolean agregar(Libro lib){
        String sql = "INSERT INTO libro (titulo,autor,year,paginas,genero,editorial,descripcion,idioma,estudiante,stock) VALUES (?,?,?,?,?,?,?,?,?,?)";
        
        try(Connection conn = connFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, lib.getTitulo());
            ps.setString(2, lib.getAutor());
            ps.setInt(3, lib.getYear());
            ps.setInt(4, lib.getPaginas());
            ps.setString(5, lib.getGenero());
            ps.setString(6, lib.getEditorial());
            ps.setString(7, lib.getDescripcion());
            ps.setString(8, lib.getIdioma());
            ps.setString(9, lib.getEstudiante());
            ps.setInt(10, lib.getStock());
            
            ps.executeUpdate();
            
            return true;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    public boolean modificar(Libro lib){
        String sql = "UPDATE libro SET titulo = ?,autor = ?,year = ?,paginas = ?,genero = ?,editorial = ?,descripcion = ?,idioma = ?,estudiante = ?,stock = ? WHERE id = ?";
        
        try(Connection conn = connFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, lib.getTitulo());
            ps.setString(2, lib.getAutor());
            ps.setInt(3, lib.getYear());
            ps.setInt(4, lib.getPaginas());
            ps.setString(5, lib.getGenero());
            ps.setString(6, lib.getEditorial());
            ps.setString(7, lib.getDescripcion());
            ps.setString(8, lib.getIdioma());
            ps.setString(9, lib.getEstudiante());
            ps.setInt(10, lib.getStock());
            ps.setInt(11, lib.getId());
            
            ps.executeUpdate();
            
            return true;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    public boolean eliminar(Libro lib){
        String sql = "DELETE FROM libro WHERE id = ?";
        
        try(Connection conn = connFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, lib.getId());
            
            
            ps.executeUpdate();
            
            return true;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
}
