public class Utente {
    private String cognome;
    private String nome;
    private String username;
    private String passwordHash;

    public Utente(String cognome, String nome, String username, String passwordHash) {
        this.cognome = cognome;
        this.nome = nome;
        this.username = username;
        this.passwordHash = passwordHash;
    }

    public String getCognome() {
        return cognome;
    }

    public String getNome() {
        return nome;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    @Override
    public String toString() {
        return cognome + AuthUtils.getSeparatore() + nome + AuthUtils.getSeparatore() + username + AuthUtils.getSeparatore() + passwordHash;
    }
}