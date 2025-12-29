//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void printInfoOboutBook(Book book) {
        System.out.println("Название книги: " + book.getName());
        System.out.println("Автор: " + book.getAuthor());
        System.out.println("Страниц в книге:  " + book.getPages());
        System.out.println("год выпуска: " + book.getYear());
    }

    public static void printInfoOboutAuthor(Author author) {
        System.out.println("Автор: " + author.getFirstName()+" "+ author.getLastName());
    }


    public static void  main(String[] args) {
        Author levTolstoy = new Author("Лев", "Толстой");
        printInfoOboutAuthor(levTolstoy);
        Book warAndPeople = new Book("Война и мир", levTolstoy, 932,1868);
        printInfoOboutBook(warAndPeople);
        warAndPeople.setYear(3000);
        System.out.println("------------------------------------------");
        Author sunTzu = new Author("Сунь","Тзи");
        printInfoOboutAuthor(sunTzu);
        Book theArtOfWar = new Book("Искусство Войны", sunTzu, 450,-512);
        printInfoOboutBook(theArtOfWar);
        theArtOfWar.setYear(2000);



    }
}