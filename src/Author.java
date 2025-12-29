public class Author {//создал класс Автор!
    private String firstName;
    private String lastName;

    public Author(String firstName, String lastName) {//конструктор?
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }
}
