package fr.stp.domain.service

/**
 * Crypto service interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface ICryptoService {
    /**
     * Generate random AES key for encryption
     *
     * @return ByteArray
     */
    fun generateKey(): ByteArray

    /**
     * Encrypt
     *
     * @param plaintext String
     * @param keyBytes ByteArray
     * @return String
     */
    fun encrypt(plaintext: String, keyBytes: ByteArray): String

    /**
     * Decrypt
     *
     * @param encryptedText String
     * @param keyBytes ByteArray
     * @return String
     */
    fun decrypt(encryptedText: String, keyBytes: ByteArray): String
}
