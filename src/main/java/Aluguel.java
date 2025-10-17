import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Aluguel {
    private LocalDate inicioContrato;
    private LocalDate fimContrato;
    private boolean ativo;
    private Inquilino inquilino;
    private Imovel imovel;
    private Corretor corretor;

    public Aluguel(Inquilino inquilino, Imovel imovel, Corretor corretor, LocalDate inicioContrato, LocalDate fimContrato) {
        if (inquilino == null
            || imovel == null
            || corretor == null
            || inicioContrato == null
            || fimContrato == null
            || fimContrato.isBefore(inicioContrato)) {
            throw new IllegalArgumentException("Um ou mais dados nulos. Mande todas as informações necessárias.");
        }

        setInquilino(inquilino);
        setImovel(imovel);
        setCorretor(corretor);
        setInicioContrato(inicioContrato);
        setFimContrato(fimContrato);
        setAtivo(false);
    }

    public void encerrarAluguel() {
        if (estaAtivo()) {
            setAtivo(false);
            imovel.setAlugado(false);
        }
    }

    public boolean estaAtivo() {
        return ativo;
    }

    public boolean validarLocacao() {
        if (inquilino.getRendaMensal() <= imovel.getValorAluguel() * 3) {
            System.out.println("Renda mensal insuficiente para alugar este imóvel.");
            return false;
        }

        if (imovel.estaAlugado()) {
            System.out.println("Imóvel não está disponível para locação.");
            return false;
        }

        long meses = ChronoUnit.MONTHS.between(inicioContrato, fimContrato);
        if (meses < 6) {
            System.out.println("Locação mínima deve ser de 6 meses.");
            return false;
        }

        return true;
    }

    public void realizarAluguel() {
        if (validarLocacao()) {
            imovel.setAlugado(true);

            setAtivo(true);

            imovel.incluirAluguel(this);
            inquilino.incluirAluguel(this);
            corretor.adicionarAluguel(this);

            corretor.calcularComissao(imovel.getValorAluguel());

            System.out.println("Aluguel realizado com sucesso!");
        } else {
            System.out.println("Não foi possível realizar o aluguel.");
        }
    }

    public LocalDate getInicioContrato() {
        return inicioContrato;
    }

    public LocalDate getFimContrato() {
        return fimContrato;
    }

    public void setInicioContrato(LocalDate inicioContrato) {
        if (inicioContrato == null) {
            throw new IllegalArgumentException("Data de início do contrato não pode ser nula.");
        }
        if(inicioContrato.isAfter(fimContrato)) {
            throw new IllegalArgumentException("Data de início do contrato não pode ser depois da data final");
        }
        this.inicioContrato = inicioContrato;
    }

    public void setFimContrato(LocalDate fimContrato) {
        if (fimContrato == null) {
            throw new IllegalArgumentException("Data de fim do contrato não pode ser nula");
        }
        if (fimContrato.isBefore(inicioContrato)) {
            throw new IllegalArgumentException("Data de fim do contrato não pode ser anterior à data de início");
        }
        this.fimContrato = fimContrato;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public Inquilino getInquilino() {
        return inquilino;
    }

    public void setInquilino(Inquilino inquilino) {
        if (inquilino == null) {
            throw new IllegalArgumentException("Inquilino não pode ser nulo");
        }
        this.inquilino = inquilino;
    }

    public Imovel getImovel() {
        return imovel;
    }

    public void setImovel(Imovel imovel) {
        if (imovel == null) {
            throw new IllegalArgumentException("Imóvel não pode ser nulo");
        }
        this.imovel = imovel;
    }

    public Corretor getCorretor() {
        return corretor;
    }

    public void setCorretor(Corretor corretor) {
        if (corretor == null) {
            throw new IllegalArgumentException("Corretor não pode ser nulo");
        }
        this.corretor = corretor;
    }
}