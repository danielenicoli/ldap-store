import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

public class AuthUtils {
    private static final String FILE_UTENTI = "users.txt";
    private static final String SEPARATORE = ";";

    public static String getSeparatore() { return SEPARATORE; }

    // Legge gli utenti da file
    public static Utente[] leggiUtenti() {
        ArrayList<Utente> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_UTENTI))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] campi = line.split(SEPARATORE);
                if (campi.length == 4) {
                    Utente u = new Utente(campi[0], campi[1], campi[2], campi[3]);
                    lista.add(u);
                }
            }
        } catch (IOException e) {
            System.out.println("Errore nella lettura del file: " + e.getMessage());
        }

        return lista.toArray(new Utente[0]);
    }

    // Salvataggio utenti
    public static boolean aggiungiUtente(String cognome, String nome, String username, String password) {
        for (Utente u : leggiUtenti()) {
            if (u.getUsername().equals(username)) {
                return false;
            }
        }

        String hashPassword = sha256(password);
        Utente nuovo = new Utente(cognome, nome, username, hashPassword);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_UTENTI, true))) {
            bw.write(nuovo.toString());
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.out.println("Errore scrittura file: " + e.getMessage());
            return false;
        }
    }

    // Restituisce l'utente se credenziali corrette, altrimenti null
    public static Utente login(String username, String password) {
        Utente[] utenti = leggiUtenti();
        String hashInserito = sha256(password);

        for (Utente u : utenti) {
            if (u.getUsername().equals(username) &&
                    u.getPasswordHash().equalsIgnoreCase(hashInserito)) {
                return u;
            }
        }

        return null;
    }

    // Calcola SHA-256
    public static String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes(StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 non supportato", e);
        }
    }
}
