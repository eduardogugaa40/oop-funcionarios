public class Gerente extends Funcionario {

    Gerente(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void calcularSalario () {
        salario += ((salario / 100)) * 20;
    }
}
