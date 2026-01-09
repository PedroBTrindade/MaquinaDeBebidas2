import java.util.Scanner;

public class Suco extends Bebida{
    Scanner sc = new Scanner(System.in);
    @Override
    public void preparar(){
        String fruta = "";
        System.out.println("Selecione um sabor de suco: \n1 - Laranja \n2 - Caju \n3 - Maracuja");
        int sabor = sc.nextInt();

        if (sabor == 1){
            fruta = "laranja";
        } else if (sabor == 2) {
            fruta = "caju";
        }else if (sabor == 3){
            System.out.println("maracujá");
        }else{
            System.out.println("Opção inválida!!!");
        }
        System.out.println("Adicionando a poupa de "+ fruta +" a mistura...");
        System.out.println("Colocando para misturar...");
        System.out.println("Seu suco de "+ fruta +" está pronto!");
    }
}
