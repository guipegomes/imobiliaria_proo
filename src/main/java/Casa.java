public class Casa extends Imovel {
    private String quadra;
    private String lote;

    public Casa(String endereco, double valorAluguel, String quadra, String lote) {
        super(endereco, valorAluguel);
        setQuadra(quadra);
        setLote(lote);
    }

    public String getQuadra() {
        return quadra;
    }

    public void setQuadra(String quadra) {
        if (quadra == null || quadra.trim().isEmpty()) {
            throw new IllegalArgumentException("Quadra não pode ser nula");
        }
        this.quadra = quadra;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        if (lote == null || lote.trim().isEmpty()) {
            throw new IllegalArgumentException("Lote não pode ser nulo");
        }
        this.lote = lote;
    }

    @Override
    public void exibirInfo() {
        System.out.println("=== INFORMAÇÕES DA CASA ===");
        System.out.println("Endereço: " + getEndereco());
        System.out.println("Quadra: " + quadra);
        System.out.println("Lote: " + lote);
        System.out.println("Valor do Aluguel: R$ " + String.format("%.2f", getValorAluguel()));
        System.out.println("Status: " + (estaAlugado() ? "Alugado" : "Disponível"));
        Inquilino inquilinoAtual = obterInquilinoAtual();
        if (inquilinoAtual != null) {
            System.out.println("Inquilino atual: " + inquilinoAtual.getNome());
        }
        System.out.println();
    }
}