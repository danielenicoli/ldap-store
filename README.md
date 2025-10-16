## LdapStore
Le credenziali di accesso _non vengono memorizzate in chiaro_, né nei file di testo né nei database, perché la conservazione di password non protette rappresenta un rischio di sicurezza. 

Per proteggere le password si utilizzano funzioni di hash, che trasformano la password in una stringa codificata in modo **unidirezionale**: ad esempio, la stessa password `123456` produce sempre lo stesso hash, ma dall'hash non è possibile risalire alla password originale. 

In questo progetto vogliamo simulare un semplice sistema di autenticazione, in cui le credenziali degli utenti sono salvate con hash `SHA-256`. Il login verifica l'accesso calcolando l'hash della password inserita dall'utente e confrontandola con quella corrispondente all'username.