public abstract class LibraryItem implements Borrowable{

    protected String title;
    protected String author;
    protected int publicationYear;

    public abstract String performAction();

    public LibraryItem(String title, String author, int publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public String exibirInformacoes() {
    return 
        "Título: " + title + "\n" + 
        "Autor: " + author + "\n" + 
        "Ano de publicação: " + publicationYear;
    }

}
