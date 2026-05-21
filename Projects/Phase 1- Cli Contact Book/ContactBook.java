import java.util.Scanner;

public class ContactBook{
    static final int MAX_CONTACTS=100;
    static String[] names=new String[MAX_CONTACTS];
    static String[] phones=new String[MAX_CONTACTS];
    static String[] emails=new String[MAX_CONTACTS];
    static int count=0;
    static Scanner sc=new Scanner(System.in);
    
    static void addContact(){
        if(count>=MAX_CONTACTS){
            System.out.println("Contact book is full.");
            return;
        }
        System.out.println("Enter name: ");
        String name=sc.nextLine();
        names[count]=name;
        System.out.println("Enter phone number: ");
        String phone=sc.nextLine();
        phones[count]=phone;
        System.out.println("Enter email: ");
        String email=sc.nextLine();
        emails[count]=email;
        count++;
         System.out.println("Contact added successfully");
         return;
    }
    static void listContacts(){
        if(count==0){
            System.out.println("Contact book is empty.");
            return;
        }
        System.out.println("Contacts in the book:");
        for(int i=0;i<count;i++){
            System.out.printf("Name: %-17s, Phone: %-17s, Email: %-1s\n", names[i], phones[i], emails[i]);
        }
    }
    static void searchContact(){
        System.out.println("Enter name to search: ");
        String name=sc.nextLine();
        for(int i=0;i<count;i++){
            if(names[i].equals(name)){
                System.out.println("Contact found: Name: "+names[i]+", Phone: "+phones[i]+", Email: "+emails[i]);
                return;
            }
        }
        System.out.println("Contact not found.");
        return;
    }
    static void deleteContact(){
        if(count==0){
            System.out.println("Contact book is empty.");
            return;
        }
        System.out.println("Enter name to delete: ");
        String name=sc.nextLine();
        for(int i=0;i<count;i++){
            if(names[i].equals(name)){
                for(int j=i;j<count-1;j++){
                    names[j]=names[j+1];
                    phones[j]=phones[j+1];
                    emails[j]=emails[j+1];
                }
                count--;
                System.out.println("Contact deleted successfully");
                return;
            }
        }
        System.out.println("Contact not found");
        return;
    }
    static void showMenu(){
        System.out.println("1 Add Contact");
        System.out.println("2 List Contacts");
        System.out.println("3 Search Contact");
        System.out.println("4 Delete Contact");
        System.out.println("5 Show Menu");
        System.out.println("6 Exit");
    }

    public static void main(String[] args) {
         System.out.println("    Contact Book    \n");
        showMenu();
        while(true){
        System.out.println("Enter the choice: ");
        var choice=sc.nextInt();
        sc.nextLine(); 
        switch(choice){
            case 1 -> addContact();
            case 2 -> listContacts();
            case 3 -> searchContact();
            case 4 -> deleteContact();
            case 5 -> showMenu();
            case 6 -> {System.out.println("Exiting...");
                        return;}
            default ->{System.out.println("Invalid choice");
                        return;}
        }

}
}
}