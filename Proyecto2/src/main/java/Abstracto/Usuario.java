
package Abstracto;


public class Usuario {
        //atributos
    private String usuario;
    private String contraseña;
    private Rol rol;
    private boolean online; 

        //constructor vacio
    public Usuario() {
    }
    
        //constructor general
    public Usuario(String usuario, String contraseña, Rol rol, boolean online) {
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.rol = rol;
        this.online = online;
    }
        
        //getters and setters
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public boolean isOnline() {
        return online;
    }

    public void setOnline(boolean online) {
        this.online = online;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
