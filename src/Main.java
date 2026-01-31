public class Main {
    public static void main(String[] args) {

        Funcionario[] funcionarios = new Funcionario[3];

        funcionarios[0] = new Funcionario("João", 1518.00);
        funcionarios[1] = new Gerente("Julia", 8000.00);
        funcionarios[2] = new Desenvolvedor("Jorge", 5500.00);

        for (Funcionario funcionario : funcionarios) {
            funcionario.calcularSalario();
            mostrarSalario(funcionario);
        }

    }

    public static void mostrarSalario(Funcionario funcionario) {
        System.out.printf("O salario de %s é: %.2f \n", funcionario.nome ,funcionario.salario);
    }
}