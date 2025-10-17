import java.util.ArrayList;
import java.util.List;

public class Corretor extends Pessoa {
    private String creci;
    private double comissao;
    private final List<Aluguel> alugueis;

    public Corretor(String cpf, String nome, String creci) {
        super(cpf, nome);

        setCreci(creci);
        this.alugueis = new ArrayList<>();
    }

    public void calcularComissao(double valorAluguel) {
        if (valorAluguel <= 0) {
            throw new IllegalArgumentException("Valor do aluguel deve ser maior que zero");
        }
        double comissaoAluguel = valorAluguel * 0.06;
        this.comissao += comissaoAluguel;
    }

    public void adicionarAluguel(Aluguel aluguel) {
        if (aluguel == null) {
            throw new IllegalArgumentException("Aluguel não pode ser nulo");
        }
        if (!alugueis.contains(aluguel)) {
            alugueis.add(aluguel);
        }
    }

    public String getCreci() {
        return creci;
    }

    public void setCreci(String creci) {
        if (creci == null || creci.trim().isEmpty()) {
            throw new IllegalArgumentException("CRECI não pode ser nulo");
        }
        this.creci = creci;
    }

    public double getComissao() {
        return comissao;
    }

    public List<Aluguel> getAlugueis() {
        return alugueis;
    }

    @Override
    public void exibirInfo() {
        System.out.println("=== INFORMAÇÕES DO CORRETOR ===");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("CRECI: " + creci);
        System.out.println("Comissão acumulada: R$ " + String.format("%.2f", comissao));
        System.out.println("Quantidade de aluguéis intermediados: " + alugueis.size());
        System.out.println();
    }
}