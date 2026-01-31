public class Desenvolvedor extends Funcionario{

    Desenvolvedor(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void calcularSalario() {
        salario += ((salario / 100)) * 10;
    }
}
