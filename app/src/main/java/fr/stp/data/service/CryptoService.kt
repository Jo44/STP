package fr.stp.data.service

import android.util.Base64
import fr.stp.domain.platform.ILogger
import fr.stp.domain.service.ICryptoService
import java.nio.charset.StandardCharsets
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

/**
 * Crypto service implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CryptoService(
    private val logger: ILogger
) : ICryptoService {
    private val tag = "Crypto_Service"

    /**
     * Generate random AES key for encryption
     *
     * @return ByteArray
     */
    override fun generateKey(): ByteArray {
        val key: ByteArray
        try {
            // Create generator
            val keyGenerator = KeyGenerator.getInstance("AES")
            keyGenerator.init(256, SecureRandom())
            // Generate key
            val secretKey = keyGenerator.generateKey()
            key = secretKey.encoded
        } catch (ex: Exception) {
            logger.e(tag, "Error while generating encryption key", ex)
            throw ex
        }
        return key
    }

    /**
     * Encrypt
     *
     * @param plaintext String
     * @param keyBytes ByteArray
     * @return String
     */
    override fun encrypt(plaintext: String, keyBytes: ByteArray): String {
        var encryptedText: String
        try {
            // Generate random IV for encryption
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            val secretKey = SecretKeySpec(keyBytes, "AES")
            cipher.init(Cipher.ENCRYPT_MODE, secretKey)
            val iv = cipher.iv
            // Encrypt plaintext bytes
            val encryptedBytes = cipher.doFinal(
                plaintext.toByteArray(StandardCharsets.UTF_8)
            )
            // Concatenate IV and ciphertext
            val combined = ByteArray(iv.size + encryptedBytes.size)
            System.arraycopy(iv, 0, combined, 0, iv.size)
            System.arraycopy(encryptedBytes, 0, combined, iv.size, encryptedBytes.size)
            // Encode IV + ciphertext as Base64
            encryptedText = Base64.encodeToString(combined, Base64.NO_WRAP)
        } catch (ex: Exception) {
            logger.e(tag, "Error while encrypting value", ex)
            encryptedText = "_unencrypted_$plaintext"
        }
        return encryptedText
    }

    /**
     * Decrypt
     *
     * @param encryptedText String
     * @param keyBytes ByteArray
     * @return String
     */
    override fun decrypt(encryptedText: String, keyBytes: ByteArray): String {
        var decryptedText: String
        // Handle values stored without encryption
        if (encryptedText.startsWith("_unencrypted_")) {
            decryptedText = encryptedText.substring("_unencrypted_".length)
        } else {
            try {
                // Decode Base64 into IV + ciphertext
                val combined = Base64.decode(encryptedText, Base64.NO_WRAP)
                // Extract IV (first 12 bytes for GCM)
                val iv = combined.copyOfRange(0, 12)
                val encryptedBytes = combined.copyOfRange(12, combined.size)
                val cipher = Cipher.getInstance("AES/GCM/NoPadding")
                val secretKey = SecretKeySpec(keyBytes, "AES")
                val gcmSpec = GCMParameterSpec(128, iv)
                // Decrypt
                cipher.init(Cipher.DECRYPT_MODE, secretKey, gcmSpec)
                val decryptedBytes = cipher.doFinal(encryptedBytes)
                decryptedText = String(decryptedBytes, StandardCharsets.UTF_8)
            } catch (ex: Exception) {
                logger.e(tag, "Error while decrypting value", ex)
                decryptedText = ""
            }
        }
        return decryptedText
    }
}
