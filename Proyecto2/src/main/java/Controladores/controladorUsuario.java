
package Controladores;
    //librerias necesarias
import Abstracto.GenerarCodigo;
import Abstracto.Genero;
import Abstracto.Rol;
import Abstracto.Usuario;
import java.util.Date;
import modelos.Estudiante;


public class controladorUsuario {
        
    private static Usuario[] usuarios = new Usuario[100];       //iniciar el vector que guarda el registro
    private static int contadorUsuarios = 0;                    //contador para control de cantidad de esacios ocupados
    
    public void agregarUsuario(String nombre, String apellido, Rol rol, Genero genero, Date fechaNacimiento, String contraseña){
        
        if (contadorUsuarios >= usuarios.length){
            System.out.println("No hay mas espacios para usuarios");
            return;
        }
        String codigo = GenerarCodigo.generarCodigo(rol);
        
        Usuario nuevoUsuario = null;
        
        switch(rol){
            case ESTUDIANTE -> {
                Estudiante estudiante = new Estudiante(
                        nombre,
                        apellido,
                        fechaNacimiento,
                        genero,
                        codigo,
                        contraseña,
                        rol,
                        false
                );
                nuevoUsuario = estudiante;
            }
            default -> System.out.println("Rol no soportado");
        }
    }
}
