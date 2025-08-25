import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Solicita os dados da conta ao usuário
        System.out.println("Por favor, digite o número da Conta: ");
        int numero = sc.nextInt();
        sc.nextLine(); // consumir a quebra de linha

        System.out.println("Por favor, digite o número da Agência: ");
        String agencia = sc.nextLine();

        System.out.println("Por favor, digite o nome do Cliente: ");
        String nomeCliente = sc.nextLine();

        System.out.println("Por favor, digite o saldo inicial: ");
        double saldo = sc.nextDouble();

        // Exibe a mensagem final
        System.out.println("Olá " + nomeCliente.concat(", obrigado por criar uma conta em nosso banco, sua agência é ")
                + agencia.concat(", conta ") + numero + " e seu saldo " + saldo + " já está disponível para saque.");

        sc.close();
    }
}