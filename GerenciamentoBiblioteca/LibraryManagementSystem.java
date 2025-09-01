public class LibraryManagementSystem {

    public static void main(String[] args) {
        
        LibraryItem livro = new Book("Hello World'", "Zé testador", 2010, "Prefiro não dizer");
        LibraryItem revista = new Magazine("Minha primeira revista", "Ninguem sabe", 2008, 06);
        LibraryItem midiaDigital = new DigitalMedia("Olá Mundo", "Você", 1998, "PDF");

        System.out.println("-------------------------------");
        System.out.println("\n" + livro.performAction());
        System.out.println(livro.exibirInformacoes() + "\n");
        System.out.println("-------------------------------");

        System.out.println(revista.performAction());
        System.out.println(revista.exibirInformacoes() + "\n");
        System.out.println("-------------------------------");

        System.out.println(midiaDigital.performAction());
        System.out.println(midiaDigital.exibirInformacoes() + "\n");

    }
}
