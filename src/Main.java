import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {

		while (true) {
			switch (Menu.Menu()) {

				case 1:
					AddCtt.addCtt();
					break;

				case 2:
					ListCtt.listContacts();
					break;

				case 3:
					SearchCtt.searchCtt(ListCtt.getContacts());
					break;

				case 4:
					RemoveCtt.removeCtt(ListCtt.getContacts());
					break;

				case 0:
					System.out.println("Fim do algoritmo.");
					return;

				default:
					System.out.println("Opção inválida.");
					break;
			}
		}
	}
}