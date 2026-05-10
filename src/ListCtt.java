import java.util.ArrayList;

public class ListCtt {

	private static ArrayList<Contact> contacts = new ArrayList<>();

	public static void addCtt(Contact contact) {
		contacts.add(contact);
	}

	public static void listContacts() {
		System.out.println("Lista de contatos: ");
		for (Contact contact : contacts) {

			System.out.println("Nome: " + contact.getName());
			System.out.println("Número: " + contact.getCellphone());
			System.out.println("Criado em: " + contact.getCreatedAt());
			System.out.println("-------------------");
		}
	}

	public static ArrayList<Contact> getContacts() {
		return contacts;
	}
}