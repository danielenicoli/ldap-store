import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        // AuthUtils.aggiungiUtente("Rossi", "Andrea", "rossi", "Password123!");
        // AuthUtils.aggiungiUtente("Verdi", "Sara", "verdi", "Password321!");

        System.out.println("=== LOGIN ===");
        System.out.print("Username: ");
        String user = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        Utente u = AuthUtils.login(user, pass);

        if (u != null)
            System.out.println("Accesso consentito! Benvenuta / o " + u.getNome() + " " + u.getCognome());
        else
            System.out.println("Username o password errati");
    }
}