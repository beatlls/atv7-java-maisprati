import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TesteFolhaDePagamento {

    public static void main(String[] args) {
        List<Funcionario> equipe = new ArrayList<>();

        equipe.add(new Gerente("Beatriz Teles", new BigDecimal("15000.00")));
        equipe.add(new Desenvolvedor("Carlos Silva", new BigDecimal("8000.00")));
        equipe.add(new Desenvolvedor("Mariana Costa", new BigDecimal("9000.00")));
        equipe.add(new Gerente("Roberto Lima", new BigDecimal("12000.00")));

        System.out.println("--- Relatório de Bônus da Equipe ---");

        NumberFormat formatadorMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        for (Funcionario f : equipe) {
            BigDecimal bonus = f.calcularBonus();
            System.out.printf("Funcionário: %-20s | Cargo: %-15s | Bônus: %s%n",
                    f.getNome(),
                    f.getClass().getSimpleName(),
                    formatadorMoeda.format(bonus));
        }

        System.out.println("--- Testando a validação de salário ---");
        try {
            System.out.println("Tentando criar um funcionário com salário negativo...");
            Funcionario invalido = new Desenvolvedor("Teste", new BigDecimal("-5000.00"));
        } catch (IllegalArgumentException e) {
            System.out.println("ERRO: " + e.getMessage());
        }

    }
}
