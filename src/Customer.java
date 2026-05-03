public class Customer {
    private String name;
    private String email;

    public Customer(String name, String email) throws EmptyValueException, InvalidEmailException {
        if (name == null || name.isEmpty()) throw new EmptyValueException("Name cannot be empty");
        if (email == null || email.isEmpty()) throw new EmptyValueException("Email cannot be empty");
        if (!email.contains("@")) throw new InvalidEmailException("Email must contain @");
        if (!email.endsWith(".cz") && !email.endsWith(".com")) throw new InvalidEmailException("Email must end with .cz or .com");
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
}
