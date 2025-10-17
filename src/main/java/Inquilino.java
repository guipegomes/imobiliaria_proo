import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Inquilino extends Pessoa {
    private double rendaMensal;
    private final List<Aluguel> alugueis;

    public Inquilino(String cpf, String nome, double rendaMensal) {
        super(cpf, nome);
        setRendaMensal(rendaMensal);
        this.alugueis = new ArrayList<>();
    }

    public void incluirAluguel(Aluguel aluguel) {
        if (aluguel == null) {
            throw new IllegalArgumentException("Aluguel não pode ser nulo");
        }
        if (!alugueis.contains(aluguel)) {
            alugueis.add(aluguel);
        }
    }

    public Iterator<Aluguel> obterAlugueis() {
        return alugueis.iterator();
    }

    public double getRendaMensal() {
        return rendaMensal;
    }

    public void setRendaMensal(double rendaMensal) {
        if (rendaMensal <= 0) {
            throw new IllegalArgumentException("Renda mensal deve ser maior que zero");
        }
        this.rendaMensal = rendaMensal;
    }

    public List<Aluguel> getAlugueis() {
        return alugueis;
    }

    @Override
    public void exibirInfo() {
        System.out.println("=== INFORMAÇÕES DO INQUILINO ===");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Renda Mensal: R$ " + String.format("%.2f", rendaMensal));
        System.out.println("Quantidade de aluguéis: " + alugueis.size());
        System.out.println();
    }
}