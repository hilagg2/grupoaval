class Cliente {
    private int id;
    private String nombre;
    private String telefono;
    private String correo;
    private double saldo;

    public Cliente(int id, String nombre, String telefono, String correo, double saldo) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.saldo = saldo;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public double getSaldo() { return saldo; }
}