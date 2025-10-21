public class Prato {
    private long id;
    private String codigo;
    private String nome;
    private int calorias;
    private double preco;
    private String ingredientes;

    public Prato() {}

    public Prato(long id, String codigo, String nome, int calorias, double preco, String ingredientes) {
        this.id = id;
        this.codigo = codigo;
        this.nome = nome;
        this.calorias = calorias;
        this.preco = preco;
        this.ingredientes = ingredientes;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCalorias() {
        return calorias;
    }

    public void setCalorias(int calorias) {
        this.calorias = calorias;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(String ingredientes) {
        this.ingredientes = ingredientes;
    }

    public String toString() {
        return "Codigo: " + codigo + "Nome: " + nome + " | Calorias: " + calorias + " | Preço: R$" + preco + " | Ingredientes: " + ingredientes;
    }

    public boolean equals(Prato outroPrato) {
        return this.codigo != null && this.codigo.equals(outroPrato.getCodigo());
    }
}
