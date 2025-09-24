public class TesteProduto {
    public static void main(String[] args) {

        System.out.println("--- 1. Criando e atualizando um produto com valores VÁLIDOS ---");
        Produto produto1 = new Produto("Notebook", 4500.00, 10);
        System.out.println("Produto criado: " + produto1);

        produto1.setPreco(4000.00);
        produto1.setQuantidadeEstoque(15);
        System.out.println("Produto atualizado: " + produto1);

        System.out.println("--- 2. Tentando atribuições INVÁLIDAS e capturando exceções ---");

        // Tentativa de definir um preço negativo
        try {
            System.out.println("Tentando definir um preço negativo...");
            produto1.setPreco(-200.00);
        } catch (IllegalArgumentException e) {
            System.out.println("ERRO:" + e.getMessage());
        }

        // Tentativa de definir uma quantidade negativa em estoque
        try {
            System.out.println("Tentando definir uma quantidade negativa...");
            produto1.setQuantidadeEstoque(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("ERRO:" + e.getMessage());
        }

        //Tentativa de setar nome nulo
        try {
            System.out.println("Tentando definir um nome nulo...");
            produto1.setNome(null);
        } catch (IllegalArgumentException e) {
            System.out.println("ERRO:" + e.getMessage());
        }

        //Tentativa de setar nome vazio
        try {
            System.out.println("Tentando definir um nome vazio...");
            produto1.setNome("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("ERRO:" + e.getMessage());
        }

        //Tentativa de criar um novo produto com dados inválidos
        try {
            System.out.println("Tentando criar um produto com dados inválidos...");
            Produto produtoInvalido = new Produto("", -100.00, -10);
        } catch (IllegalArgumentException e) {
            System.out.println("ERRO:" + e.getMessage());
        }

        System.out.println("--- 3. Verificando o estado final do produto ---");
        System.out.println("O estado do produto1 não foi alterado pelas tentativas inválidas: ");
    }
}
