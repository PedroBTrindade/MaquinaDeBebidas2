import java.util.Scanner;

public class MaquinaDeBebidas {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("--- Máquina de Bebidas Acordar ---");
        System.out.println("Escolha sua bebida:\n1 - Café \n2 - Chá \n3 - Suco");
        int escolha = sc.nextInt();
        Bebida bebidaSelecionada = null;

        if (escolha == 1) {
            bebidaSelecionada = new Cafe();

        } else if (escolha == 2) {
            bebidaSelecionada = new Cha();
        } else if (escolha == 3) {
            bebidaSelecionada = new Suco();
        }else {
            System.out.println("Opção inválida!!!");
        }

        if (bebidaSelecionada != null) {
            System.out.println("Iniciando preparo...");
            bebidaSelecionada.preparar();
        }
        sc.close();
    }
}