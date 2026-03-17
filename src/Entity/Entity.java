package Entity;

public class Entity extends Parameters{
    
    private int id;
    private String nombre, telefono, ciudad;

    public Entity(int id, String nombre, String telefono, String ciudad) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.ciudad = ciudad;
        
        this.setItExist(false);
        this.setMessage("");   
    }

    public Entity() {
        this.setItExist(false);
        this.setMessage("");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
     
}
