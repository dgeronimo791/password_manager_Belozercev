public class PasswordManager {

    private CryptoService crypto;
    private DistributedStorage storage;

    public PasswordManager(CryptoService crypto, DistributedStorage storage) {
        this.crypto = crypto;
        this.storage = storage;
    }

    public void savePassword(String id, String password) throws Exception {
        String encrypted = crypto.encrypt(password);
        storage.save(id, encrypted);
    }

    public String loadPassword(String id) throws Exception {
        String encrypted = storage.load(id);
        if (encrypted == null) return null;
        return crypto.decrypt(encrypted);
    }
}
