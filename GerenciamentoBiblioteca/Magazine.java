public class Magazine extends LibraryItem {

    private int issueNumber;

     public Magazine(String title, String author, int publicationYear, int issueNumber) {
        super(title, author, publicationYear);
        this.issueNumber = issueNumber;
    }

    public String flipPages() {
        return "Folheando as páginas da revista " + title;
    }

    @Override
    public String exibirInformacoes() {
        String infoBase = super.exibirInformacoes();

        return infoBase + "\nNúmero da edição: " + issueNumber;
    }

    @Override
    public String performAction() {
        return flipPages(); 
    }

    @Override
    public void borrow() {
        System.out.println("Revista emprestada com sucesso!\n" + exibirInformacoes());
    }

    @Override
    public void returnItem() {
        System.out.println("Revista devolvida com sucesso!\n" + exibirInformacoes());
    }
}
