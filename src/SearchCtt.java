import java.util.Scanner;
import java.util.ArrayList;


public class SearchCtt {
	public static void searchCtt(ArrayList<Contact> contacts) {
			Scanner t = new Scanner(System.in);
			System.out.println("Insira o nome do contato que deseja buscar: ");
			String contactName = t.nextLine();
			for (Contact contact : contacts) {
				if(contact.getName().equalsIgnoreCase(contactName)){
					System.out.println("Nome: " + contact.getName());
					System.out.println("Número: " + contact.getCellphone());
					System.out.println("Criado em: " + contact.getCreatedAt());
					return;
				}
			}
			System.out.println("Contato não encontrado!");
	}
}
