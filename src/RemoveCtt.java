import java.util.ArrayList;
import java.util.Scanner;

public class RemoveCtt {
	public static void removeCtt(ArrayList<Contact> contacts) {
		Scanner t = new Scanner(System.in);
		System.out.println("Insira o nome do contato que deseja remover: ");
		String contactName = t.nextLine();
		for (Contact contact : contacts) {
			if(contact.getName().equalsIgnoreCase(contactName)){
				contacts.remove(contact);
				System.out.println("Contato removido com sucesso!");
				return;
			}
		}
		System.out.println("Contato não encontrado!");
	}
}
