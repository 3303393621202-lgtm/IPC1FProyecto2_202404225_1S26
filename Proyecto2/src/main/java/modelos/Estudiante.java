
package modelos;

import Abstracto.Genero;    //emun genero
import Abstracto.Rol;
import Abstracto.Usuario;   //clase madre
import java.util.Date;  //fecha


public class Estudiante extends Usuario{
        //atributos estudiante
    private String nombre;
    private String apellido;
    private Date fechaNacimiento;
    private Genero genero;
    
        //constructor vacio

    public Estudiante() {
    }
    
        //constructor completo

    public Estudiante(String nombre, String apellido, Date fechaNacimiento, Genero genero, String usuario, String contraseña, Rol rol, boolean online) {
        super(usuario, contraseña, rol, online);
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
    }
    
        //getters and setters
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }
    
    /*
    @Override                           //se usa para sobre escribir en Usuario
    public boolean isOnline(){      
        return true;
    }
    */
}
