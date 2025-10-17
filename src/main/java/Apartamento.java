public class Apartamento extends Imovel {
    private String nomeEdificio;
    private int andar;

    public Apartamento(String endereco, double valorAluguel, String nomeEdificio, int andar) {
        super(endereco, valorAluguel);
        setNomeEdificio(nomeEdificio);
        setAndar(andar);
    }

    public String getNomeEdificio() {
        return nomeEdificio;
    }

    public void setNomeEdificio(String nomeEdificio) {
        if (nomeEdificio == null || nomeEdificio.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do edifício não pode ser nulo ou vazio");
        }
        this.nomeEdificio = nomeEdificio;
    }

    public int getAndar() {
        return andar;
    }

    public void setAndar(int andar) {
        if (andar <= 0) {
            throw new IllegalArgumentException("Andar deve ser maior que zero");
        }
        this.andar = andar;
    }

    @Override
    public void exibirInfo() {
        System.out.println("=== INFORMAÇÕES DO APARTAMENTO ===");
        System.out.println("Endereço: " + getEndereco());
        System.out.println("Nome do Edifício: " + nomeEdificio);
        System.out.println("Andar: " + andar);
        System.out.println("Valor do Aluguel: R$ " + String.format("%.2f", getValorAluguel()));
        System.out.println("Status: " + (estaAlugado() ? "Alugado" : "Disponível"));
        Inquilino inquilinoAtual = obterInquilinoAtual();
        if (inquilinoAtual != null) {
            System.out.println("Inquilino atual: " + inquilinoAtual.getNome());
        }
        System.out.println();
    }
}