import java.math.BigDecimal;

public class Analista extends Funcionario {

    public Analista(String nome, BigDecimal salario) {
        super(nome, salario);
    }

    @Override
    public BigDecimal calcularBonus() {
        return this.salario.multiply(new BigDecimal(0.15));
    }
}
