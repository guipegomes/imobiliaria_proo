import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class Imovel implements ExibeDados {
    private String endereco;
    private double valorAluguel;
    private boolean alugado;
    private final List<Aluguel> alugueis;

    public Imovel(String endereco, double valorAluguel) {

        setEndereco(endereco);
        setValorAluguel(valorAluguel);
        this.alugado = false;
        this.alugueis = new ArrayList<>();
    }

    public Inquilino obterInquilinoAtual() {
        for (Aluguel aluguel : alugueis) {
            if (aluguel.estaAtivo()) {
                return aluguel.getInquilino();
            }
        }
        return null;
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

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new IllegalArgumentException("Endereço não pode ser nulo");
        }
        this.endereco = endereco;
    }

    public double getValorAluguel() {
        return valorAluguel;
    }

    public void setValorAluguel(double valorAluguel) {
        if (valorAluguel <= 0) {
            throw new IllegalArgumentException("Valor do aluguel deve ser maior que zero");
        }
        this.valorAluguel = valorAluguel;
    }

    public boolean estaAlugado() {
        return alugado;
    }

    public void setAlugado(boolean alugado) {
        this.alugado = alugado;
    }

    public List<Aluguel> getAlugueis() {
        return alugueis;
    }
}