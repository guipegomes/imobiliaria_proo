import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        System.out.println("#  SISTEMA DE GERENCIAMENTO - IMOBILIÁRIA\n");

        Proprietario prop1 = new Proprietario("111.111.111-11", "João Silva", "(16) 99999-1111", "12345-6");
        Proprietario prop2 = new Proprietario("222.222.222-22", "Maria Santos", "(16) 99999-2222", "54321-9");

        Casa casa1 = new Casa("Rua das Flores, 123", 1500.0, "A", "10");
        Casa casa2 = new Casa("Rua dos Ipês, 456", 1200.0, "B", "15");
        Apartamento apto1 = new Apartamento("Av. Principal, 789", 2000.0, "Edifício Sunset", 5);
        Apartamento apto2 = new Apartamento("Rua Central, 321", 1800.0, "Residencial Horizonte", 12);


        prop1.incluirImovel(casa1);
        prop1.incluirImovel(apto1);
        prop2.incluirImovel(casa2);
        prop2.incluirImovel(apto2);

        Inquilino inquilino1 = new Inquilino("333.333.333-33", "Pedro Oliveira", 5000.0);
        Inquilino inquilino2 = new Inquilino("444.444.444-44", "Ana Costa", 7000.0);
        Inquilino inquilino3 = new Inquilino("555.555.555-55", "Carlos Souza", 6000.0);
        Inquilino inquilino4 = new Inquilino("777.777.777-77", "Fernanda Lima", 3000.0);

        Corretor corretor = new Corretor("666.666.666-66", "Roberto Corretor", "CRECI-12345");

        System.out.println("#  EXIBINDO INFORMAÇÕES INICIAIS DOS IMÓVEIS\n");

        casa1.exibirInfo();
        casa2.exibirInfo();
        apto1.exibirInfo();
        apto2.exibirInfo();

        System.out.println("#  REALIZANDO ALUGUÉIS\n");

        LocalDate inicio1 = LocalDate.of(2025, 1, 1);
        LocalDate fim1 = LocalDate.of(2025, 7, 1);
        Aluguel aluguel1 = new Aluguel(inquilino1, casa1, corretor, inicio1, fim1);

        System.out.println("- Tentando alugar Casa 1 para Pedro Oliveira:");
        aluguel1.realizarAluguel();
        System.out.println();

        LocalDate inicio2 = LocalDate.of(2025, 2, 1);
        LocalDate fim2 = LocalDate.of(2025, 8, 1);
        Aluguel aluguel2 = new Aluguel(inquilino2, apto1, corretor, inicio2, fim2);

        System.out.println("- Tentando alugar Apartamento 1 para Ana Costa:");
        aluguel2.realizarAluguel();
        System.out.println();

        // renda insuficiente
        LocalDate inicio3 = LocalDate.of(2025, 3, 1);
        LocalDate fim3 = LocalDate.of(2025, 9, 1);
        Aluguel aluguel3 = new Aluguel(inquilino4, apto2, corretor, inicio3, fim3);

        System.out.println("- Tentando alugar Apartamento 2 para Carlos Souza (renda insuficiente):");
        aluguel3.realizarAluguel();
        System.out.println();

        // período menor que 6 meses
        LocalDate inicio4 = LocalDate.of(2025, 4, 1);
        LocalDate fim4 = LocalDate.of(2025, 7, 1); // Apenas 3 meses
        Aluguel aluguel4 = new Aluguel(inquilino2, casa2, corretor, inicio4, fim4);

        System.out.println("- Tentando alugar Casa 2 por apenas 3 meses:");
        aluguel4.realizarAluguel();
        System.out.println();

        // imóvel já alugado
        Aluguel aluguel5 = new Aluguel(inquilino3, casa1, corretor, inicio1, fim1);

        System.out.println("- Tentando alugar Casa 1 que já está alugada:");
        aluguel5.realizarAluguel();
        System.out.println();


        System.out.println("#  EXIBINDO INFORMAÇÕES APÓS ALUGUÉIS\n");

        casa1.exibirInfo();
        apto1.exibirInfo();


        System.out.println("#  INFORMAÇÕES DOS PROPRIETÁRIOS\n");

        prop1.exibirInfo();
        prop2.exibirInfo();

        System.out.println("#  INFORMAÇÕES DOS INQUILINOS\n");

        inquilino1.exibirInfo();
        inquilino2.exibirInfo();
        inquilino3.exibirInfo();

        System.out.println("#  INFORMAÇÕES DO CORRETOR\n");

        corretor.exibirInfo();

        System.out.println("#  TESTANDO ENCERRAMENTO DE ALUGUEL\n");

        System.out.println("- Encerrando aluguel da Casa 1:");
        aluguel1.encerrarAluguel();
        casa1.exibirInfo();

        System.out.println("- Proprietário 1:");
        prop1.exibirInfo();

        System.out.println("#  FIM");
    }
}