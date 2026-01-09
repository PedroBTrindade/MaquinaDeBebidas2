public class Cafe  extends Bebida{
    @Override
    public void preparar(){
        System.out.println("Moendo grãos...");
        System.out.println("Passando a água quente...");
        System.out.println("Seu café está pronto!");
    }
}
