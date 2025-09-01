public class DigitalMedia extends LibraryItem{

    private String fileFormat;

     public DigitalMedia(String title, String author, int publicationYear, String fileFormat) {
        super(title, author, publicationYear);
        this.fileFormat = fileFormat;
    }


    public String play() {
        return "Reproduzindo a mídia digital: " + title;
    }

    @Override
    public String exibirInformacoes() {
        String infoBase = super.exibirInformacoes();

        return infoBase + "\nFormato do arquivo: " + fileFormat;
    }

    @Override
    public String performAction() {
        return play(); 
    }

    @Override
    public void borrow() {
        System.out.println("Mídia digital emprestada com sucesso!\n" + exibirInformacoes());
    }

    @Override
    public void returnItem() {
        System.out.println("Mídia digital devolvida com sucesso!\n" + exibirInformacoes());
    }
}
