public enum TipoComida {

    PIZZA("CM-001", "Pizza tradicional o especial", 0.12),
    HAMBURGUESA("CM-002", "Hamburguesas de carne o pollo", 0.10),
    BEBIDA("CM-003", "Bebidas frías o calientes", 0.08),
    POSTRE("CM-004", "Postres dulces", 0.12),
    ENSALADA("CM-005", "Ensaladas y entradas", 0.08),
    COMBO("CM-006", "Combos especiales (comida + bebida)", 0.14);

    private final String codigo;
    private final String descripcion;
    private final double impuesto;

    TipoComida(String codigo, String descripcion, double impuesto){
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.impuesto = impuesto;
    }

    public String getCodigo() { return codigo; }
    public String getDescripcion() { return descripcion; }
    public double getImpuesto() { return impuesto; }

    @Override
    public String toString(){
        return descripcion + " (cod:" + codigo + ", imp:" + (int)(impuesto*100) + "%)";
    }
}

