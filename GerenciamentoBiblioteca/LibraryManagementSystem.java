public class LibraryManagementSystem {

    public static void main(String[] args) {
        
        Book livro = new Book("Hello World'", "Zé testador", 2010, "Prefiro não dizer");
        Magazine revista = new Magazine("Minha primeira revista", "Ninguem sabe", 2008, 06);
        DigitalMedia midiaDigital = new DigitalMedia("Olá Mundo", "Você", 1998, "PDF");

        System.out.println("-------------------------------");
        System.out.println("\n" + livro.readSample());
        System.out.println(livro.exibirInformacoes() + "\n");
        System.out.println("-------------------------------");

        System.out.println(revista.flipPages());
        System.out.println(revista.exibirInformacoes() + "\n");
        System.out.println("-------------------------------");

        System.out.println(midiaDigital.play());
        System.out.println(midiaDigital.exibirInformacoes() + "\n");
        System.out.println("-------------------------------");

    }
}
