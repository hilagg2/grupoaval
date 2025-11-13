class Sucursal {
    private int id;
    private String direccion;
    private Gerente gerente;

    public Sucursal(int id, String direccion, Gerente gerente) {
        this.id = id;
        this.direccion = direccion;
        this.gerente = gerente;
    }

    public int getId() { return id; }
    public String getDireccion() { return direccion; }
    public Gerente getGerente() { return gerente; }
}
