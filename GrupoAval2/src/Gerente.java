class Gerente {
    private int cedula;
    private String nombre;
    private String telefono;
    private String direccion;
    private String correo;

    public Gerente(int cedula, String nombre, String telefono, String direccion, String correo) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
        this.correo = correo;
    }

    public int getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
    public String getCorreo() { return correo; }
}