import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.Cipher;

public class RSAApp {

    public static void main(String[] args) throws Exception {

        // Génération des clés
        KeyPairGenerator generator =
                KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);

        KeyPair keyPair = generator.generateKeyPair();
        PublicKey publicKey = keyPair.getPublic();
        PrivateKey privateKey = keyPair.getPrivate();

        String message = "Bonjour tout le monde";

        // Chiffrement avec la clé publique
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] encryptedMsg = cipher.doFinal(message.getBytes());

        // Déchiffrement avec la clé privée
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decryptedMsg = cipher.doFinal(encryptedMsg);

        System.out.println("Message déchiffré : "
                + new String(decryptedMsg));
    }
}
