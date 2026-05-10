import java.util.Scanner;

public class AddCtt {
    public static void addCtt(){
        Contact contact = new Contact("", "");
        Scanner t = new Scanner(System.in);
        System.out.println("Qual o nome do  contato que quer adicionar");
        contact.setName(t.nextLine());
        System.out.println("Qual é o numero do contato que quer adicionar");
        contact.setCellphone(t.nextLine());
        ListCtt.addCtt(contact);
        System.out.println("contato adicionado com sucesso!");
    }
}
