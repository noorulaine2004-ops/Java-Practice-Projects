import java.util.Scanner;
record Contact(String name,String phone,String email){
    public Contact{
        if(name==null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        if(phone==null || phone.isBlank()){
            throw new IllegalArgumentException("Phone cannot be null or blank");
        }
        name=name.trim();
        phone=phone.trim();
        email=email==null?null:email.trim().toLowerCase();
    }
}
interface ContactRepository{
    void add(Contact c);
    Contact[] findByName(String name);
    Contact[] getAll();
    boolean delete(String name);
    int count();
}
class InMemoryContactRepository implements ContactRepository{
    private Contact[] contacts= new Contact[100];
    private int count=0;

    @Override
    public void add(Contact c){
        if(count>=contacts.length){
            throw new IllegalArgumentException("Repository is full");
        }
        contacts[count++]=c;
    }
    @Override
    public Contact[] findByName(String name){
       for(int i=0;i<count;i++){
            if(contacts[i]!=null && contacts[i].name().equalsIgnoreCase(name)){
                return new Contact[]{contacts[i]};
            }
        }
        return new Contact[0];
    }
    @Override
    public Contact[] getAll(){       
        Contact[] result=new Contact[count];
        int index=0;
           for(int i=0;i<count;i++){
                if(contacts[i]!=null){
                    result[index++]=contacts[i];
                }
            }
        return result;
    }
    @Override
    public boolean delete(String name){
        for(int i=0;i<count;i++){
            if(contacts[i]!=null && contacts[i].name().equalsIgnoreCase(name)){
                for(int j=i;j<count-1;j++){
                    contacts[j]=contacts[j+1];
                }contacts[count-1]=null;
                count--;   
                return true;
            }
        }
        return false;
    }
    @Override
    public int count(){
        int total=0;
        for(int i=0;i<count;i++){
            if(contacts[i]!=null){
                total++;
            }
        }return total;
    }
}
class ContactNotFoundException extends RuntimeException{
    public ContactNotFoundException(String message){
        super(message);
    }
}
class ContactService{
    private final ContactRepository repository;
    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }
    public void addContact(String name, String phone, String email) {
        Contact contact = new Contact(name, phone, email);
        repository.add(contact);
    }
    public Contact[] searchContact(String name) {
        Contact[] result = repository.findByName(name);
        if (result.length == 0) {
            throw new ContactNotFoundException("Contact with name '" + name + "' not found");
        }
        return result;
    }
    public Contact[] getAllContacts() {
        return repository.getAll();
    }
    public void deleteContact(String name) {
        boolean deleted = repository.delete(name);
        if (!deleted) {
            throw new ContactNotFoundException("Contact with name '" + name + "' not found");
        }
    }
    public int totalContacts() {
        return repository.count();
    }
}
public class OopContactBook {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ContactRepository repository =new InMemoryContactRepository();
        ContactService service =new ContactService(repository);
        while (true) {
            System.out.println("\n===== CONTACT BOOK =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. View All Contacts");
            System.out.println("4. Delete Contact");
            System.out.println("5. Count Contacts");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
                continue;
            }
            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter phone: ");
                        String phone = scanner.nextLine();
                        System.out.print("Enter email: ");
                        String email = scanner.nextLine();
                        service.addContact(name, phone, email);
                        System.out.println("Contact added successfully");
                    }
                    case 2 -> {
                        System.out.print("Enter name to search: ");
                        String name = scanner.nextLine();
                        Contact[] contacts =service.searchContact(name);
                        for (Contact c : contacts) {
                            System.out.println("\nName  : " + c.name());
                            System.out.println("Phone : " + c.phone());
                            System.out.println("Email : " + c.email());
                        }
                    }
                    case 3 -> {
                        Contact[] contacts =service.getAllContacts();
                        if (contacts.length == 0) {
                            System.out.println("No contacts found");
                            break;
                        }
                        for (Contact c : contacts) {
                            System.out.println("\nName  : " + c.name());
                            System.out.println("Phone : " + c.phone());
                            System.out.println("Email : " + c.email());
                        }
                    }
                    case 4 -> {
                        System.out.print("Enter name to delete: ");
                        String name = scanner.nextLine();
                        service.deleteContact(name);
                        System.out.println("Contact deleted successfully");
                    }
                    case 5 -> {
                        System.out.println("Total contacts: "+ service.totalContacts()
                        );
                    }
                    case 6 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid option");
                }
            } catch (IllegalArgumentException |
                     ContactNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}