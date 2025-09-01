public class Book extends LibraryItem{

    private String genero;

    public Book(String title, String author, int publicationYear, String genero) {
        super(title, author, publicationYear);
        this.genero = genero;
    }
    
    public String readSample() {
        return "Exibindo uma amostra do livro " + title;
    }

    @Override
    public String exibirInformacoes() {
        String infoBase = super.exibirInformacoes();

        return infoBase + "\nGênero: " + genero;
    }

    @Override
    public String performAction() {
        return readSample(); 
    }

    @Override
    public void borrow() {
        System.out.println("Livro emprestado com sucesso!\n" + exibirInformacoes());
    }

    @Override
    public void returnItem() {
        System.out.println("Livro devolvido com sucesso!\n" + exibirInformacoes());
    }
}
