import java.util.*;

public class ContactBook{

record Contact(String name,String phone,String email){}

Map<String,Contact> contacts=new HashMap<>();

public void add(Contact c){
String key=c.name().toLowerCase();
if(contacts.containsKey(key)){
System.out.println("Duplicate contact not allowed.");
return;
}
contacts.put(key,c);
}

public Optional<Contact> find(String name){
return Optional.ofNullable(contacts.get(name.toLowerCase()));
}

public void update(String name,Contact upd){
String key=name.toLowerCase();
if(!contacts.containsKey(key)){
throw new RuntimeException("Contact not found");
}
contacts.put(upd.name().toLowerCase(),upd);
if(!key.equals(upd.name().toLowerCase())){
contacts.remove(key);
}
}

public boolean delete(String name){
return contacts.remove(name.toLowerCase())!=null;
}

public List<Contact> searchByPhone(String pfx){
List<Contact> result=new ArrayList<>();
for(Contact c:contacts.values()){
if(c.phone().startsWith(pfx)){
result.add(c);
}
}
return result;
}

public void printAll(){
List<Contact> list=new ArrayList<>(contacts.values());
list.sort(Comparator.comparing(Contact::name,String.CASE_INSENSITIVE_ORDER));
for(Contact c:list){
System.out.println(c);
}
}

public static void main(String[] args){

ContactBook book=new ContactBook();

book.add(new Contact("Alice","9876543210","alice@gmail.com"));
book.add(new Contact("Bob","9123456789","bob@gmail.com"));
book.add(new Contact("Charlie","9871111111","charlie@gmail.com"));
book.add(new Contact("David","9988776655","david@gmail.com"));
book.add(new Contact("Eva","9012345678","eva@gmail.com"));
book.add(new Contact("Frank","9872222222","frank@gmail.com"));
book.add(new Contact("Grace","9345678901","grace@gmail.com"));
book.add(new Contact("Helen","9873333333","helen@gmail.com"));

System.out.println("Find Bob:");
System.out.println(book.find("BOB"));

book.update("Eva",new Contact("Eva","9999999999","eva_new@gmail.com"));

System.out.println("\nDelete David:");
System.out.println(book.delete("David"));

System.out.println("\nPhone Prefix 987:");
for(Contact c:book.searchByPhone("987")){
System.out.println(c);
}

System.out.println("\nAll Contacts:");
book.printAll();
}
}