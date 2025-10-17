import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Proprietario extends Pessoa {
    private String telefone;
    private String numContaBancaria;
    private final List<Imovel> imoveis;

    public Proprietario(String cpf, String nome, String telefone, String numContaBancaria) {
        super(cpf, nome);

        setTelefone(telefone);
        setNumContaBancaria(numContaBancaria);
        this.imoveis = new ArrayList<>();
    }

    public double calcularRendimentoMensal() {
        double rendimentoTotal = 0.0;
        for (Imovel imovel : imoveis) {
            Inquilino inquilinoAtual = imovel.obterInquilinoAtual();
            if (inquilinoAtual != null) {
                rendimentoTotal += imovel.getValorAluguel();
            }
        }
        return rendimentoTotal;
    }

    public Iterator<Imovel> obterImoveisVagos() {
        List<Imovel> imoveisVagos = new ArrayList<>();
        for (Imovel imovel : imoveis) {
            if (!imovel.estaAlugado()) {
                imoveisVagos.add(imovel);
            }
        }
        return imoveisVagos.iterator();
    }

    public void incluirImovel(Imovel imovel) {
        if (imovel == null) {
            throw new IllegalArgumentException("Imóvel não pode ser nulo");
        }
        if (!imoveis.contains(imovel)) {
            imoveis.add(imovel);
        }
    }

    public void removerImovel(Imovel imovel) {
        if (imovel == null) {
            throw new IllegalArgumentException("Imóvel não pode ser nulo");
        }
        imoveis.remove(imovel);
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Telefone não pode ser nulo ou vazio");
        }
        this.telefone = telefone;
    }

    public String getNumContaBancaria() {
        return numContaBancaria;
    }

    public void setNumContaBancaria(String numContaBancaria) {
        if (numContaBancaria == null || numContaBancaria.trim().isEmpty()) {
            throw new IllegalArgumentException("Número da conta bancária não pode ser nulo ou vazio");
        }
        this.numContaBancaria = numContaBancaria;
    }

    public List<Imovel> getImoveis() {
        return imoveis;
    }

    @Override
    public void exibirInfo() {
        System.out.println("=== INFORMAÇÕES DO PROPRIETÁRIO ===");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Telefone: " + telefone);
        System.out.println("Conta Bancária: " + numContaBancaria);
        System.out.println("Quantidade de imóveis: " + imoveis.size());
        System.out.println("Rendimento mensal: R$ " + String.format("%.2f", calcularRendimentoMensal()));
        System.out.println();
    }
}