package app;
import com.example.Email;
public class Main {
    public static void main(String[] args) {

        Email validator = new Email();

        System.out.println("=== DEMO EMAIL ===");
        System.out.println("cliente123@tienda.com -> " + validator.isValidEmail("cliente123@tienda.com"));
        System.out.println("usuario.gmail.com -> " + validator.isValidEmail("usuario.gmail.com"));
        System.out.println("usuario@com -> " + validator.isValidEmail("usuario@com"));
    }
}