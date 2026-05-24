package fr.stp.data.platform

import android.content.Context
import android.util.Base64
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import fr.stp.R
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IUserPreference
import fr.stp.domain.service.ICryptoService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import org.json.JSONObject
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.temporal.ChronoUnit

/**
 * User preference implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class UserPreference(
    private val context: Context,
    private val cryptoService: ICryptoService,
    private val logger: ILogger
) : IUserPreference {
    private val tag = "User_Preference"
    private val prefsName = context.getString(R.string.prefs)
    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = prefsName)

    /**
     * Preference keys
     */
    private object PreferencesKeys {
        val CRYPTO_KEY = stringPreferencesKey("crypto_key")
        val NAME = stringPreferencesKey("name")
        val EMAIL = stringPreferencesKey("email")
        val ROLE = stringPreferencesKey("role")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
        val REFRESH_EXPIRY = stringPreferencesKey("refresh_expiry")
        val STPT = stringPreferencesKey("stpt")
        val JWT = stringPreferencesKey("jwt")
        val GEO_LOC_PERMISSION = stringPreferencesKey("geo_loc_permission")
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                      GLOBAL                                          /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve encryption key
     *
     * @return ByteArray
     */
    private suspend fun getCryptoKey(): ByteArray {
        var cryptoKey: ByteArray
        // Retrieve preferences
        val preferences = context.dataStore.data.first()
        val encryptedKey = preferences[PreferencesKeys.CRYPTO_KEY]
        // Check encryption key
        if (encryptedKey != null) {
            // If key exists, decode it and return it
            cryptoKey = Base64.decode(encryptedKey, Base64.NO_WRAP)
        } else {
            // If key does not exist, create new one
            val newKey = cryptoService.generateKey()
            val encodedKey = Base64.encodeToString(newKey, Base64.NO_WRAP)
            // Save new key in DataStore
            context.dataStore.edit { prefs ->
                prefs[PreferencesKeys.CRYPTO_KEY] = encodedKey
            }
            cryptoKey = newKey
        }
        return cryptoKey
    }

    /**
     * Retrieve stored preference value
     *
     * @param key Preferences.Key<T>
     * @param defaultValue T?
     * @return Flow<T?>
     */
    private fun <T> getData(key: Preferences.Key<T>, defaultValue: T? = null): Flow<T?> {
        return try {
            context.dataStore.data
                .catch { ex ->
                    logger.e(tag, "Error while reading stored preferences", ex)
                    throw ex
                }
                .map { preferences ->
                    preferences[key] ?: defaultValue
                }
        } catch (ex: Exception) {
            logger.e(tag, "Error while retrieving a stored preference value", ex)
            flowOf(defaultValue)
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                 GETTERS / SETTERS                                    /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve encrypted string value
     *
     * @param key Preferences.Key<String>
     * @return String?
     */
    private suspend fun getString(key: Preferences.Key<String>): String? {
        // Retrieve encrypted value
        val encryptedValue = getData(key).first() ?: return null
        // Decrypt value
        val decrypted = cryptoService.decrypt(encryptedValue, getCryptoKey())
        return decrypted.ifBlank { null }
    }

    /**
     * Save encrypted string value
     *
     * @param key Preferences.Key<String>
     * @param value String?
     * @return Unit
     */
    private suspend fun saveString(key: Preferences.Key<String>, value: String?) {
        // Remove key if value is null
        if (value == null) {
            context.dataStore.edit { preferences ->
                preferences.remove(key)
            }
        } else {
            // Encrypt value
            val encrypted = cryptoService.encrypt(value, getCryptoKey())
            // Save encrypted value
            context.dataStore.edit { preferences ->
                preferences[key] = encrypted
            }
        }
    }

    /**
     * Retrieve encrypted numeric value
     *
     * @param key Preferences.Key<String>
     * @param defaultValue Long
     * @return Long
     */
    private suspend fun getLong(
        key: Preferences.Key<String>,
        defaultValue: Long = 0L
    ): Long {
        // Retrieve encrypted value
        val encryptedValue = getData(key).first() ?: return defaultValue
        // Decrypt value
        val decrypted = cryptoService.decrypt(encryptedValue, getCryptoKey())
        return if (decrypted.isBlank()) defaultValue else decrypted.toLongOrNull() ?: defaultValue
    }

    /**
     * Save encrypted numeric value
     *
     * @param key Preferences.Key<String>
     * @param value Long?
     * @return Unit
     */
    private suspend fun saveLong(key: Preferences.Key<String>, value: Long?) {
        // Remove key if value is null
        if (value == null) {
            context.dataStore.edit { preferences ->
                preferences.remove(key)
            }
        } else {
            // Convert value to String
            val stringValue = value.toString()
            // Encrypt value
            val encrypted = cryptoService.encrypt(stringValue, getCryptoKey())
            // Save encrypted value
            context.dataStore.edit { preferences ->
                preferences[key] = encrypted
            }
        }
    }

    /**
     * Retrieve encrypted boolean value
     *
     * @param key Preferences.Key<String>
     * @param defaultValue Boolean
     * @return Boolean
     */
    private suspend fun getBoolean(
        key: Preferences.Key<String>,
        defaultValue: Boolean = false
    ): Boolean {
        // Retrieve encrypted value
        val encryptedValue = getData(key).first() ?: return defaultValue
        // Decrypt value
        val decrypted = cryptoService.decrypt(encryptedValue, getCryptoKey())
        return if (decrypted.isBlank()) defaultValue else decrypted.toBooleanStrictOrNull()
            ?: defaultValue
    }

    /**
     * Save encrypted boolean value
     *
     * @param key Preferences.Key<String>
     * @param value Boolean?
     * @return Unit
     */
    private suspend fun saveBoolean(key: Preferences.Key<String>, value: Boolean?) {
        // Remove key if value is null
        if (value == null) {
            context.dataStore.edit { preferences ->
                preferences.remove(key)
            }
        } else {
            // Convert value to String
            val stringValue = value.toString()
            // Encrypt value
            val encrypted = cryptoService.encrypt(stringValue, getCryptoKey())
            // Save encrypted value
            context.dataStore.edit { preferences ->
                preferences[key] = encrypted
            }
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                       CLEAR                                          /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Delete stored data (Name / Email / Role / Refresh Token / STPT / JWT)
     *
     * @return Unit
     */
    override suspend fun clearDatas() {
        context.dataStore.edit { preferences ->
            preferences.remove(PreferencesKeys.NAME)
            preferences.remove(PreferencesKeys.EMAIL)
            preferences.remove(PreferencesKeys.ROLE)
            preferences.remove(PreferencesKeys.REFRESH_TOKEN)
            preferences.remove(PreferencesKeys.REFRESH_EXPIRY)
            preferences.remove(PreferencesKeys.STPT)
            preferences.remove(PreferencesKeys.JWT)
        }
        logger.i(tag, "User preference data cleared")
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                         JWT                                          /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve JWT
     *
     * @return String?
     */
    override suspend fun getJWT(): String? {
        var result: String? = null
        try {
            // Retrieve JWT
            val jwt = getString(PreferencesKeys.JWT)
            if (!jwt.isNullOrEmpty()) {
                // Retrieve payload
                val parts = jwt.split(".")
                if (parts.size == 3) {
                    // Retrieve expiration time
                    val payloadJson = String(Base64.decode(parts[1], Base64.URL_SAFE))
                    val payload = JSONObject(payloadJson)
                    val exp = payload.optLong("exp", 0)
                    if (exp != 0L) {
                        // Check whether JWT is expired (or expire in less than 10 seconds)
                        if (exp * 1000 > System.currentTimeMillis() + 10000) {
                            // Return JWT if still valid
                            result = jwt
                            logger.i(tag, "JWT retrieved successfully")
                        } else {
                            logger.i(tag, "JWT expired")
                        }
                    }
                }
            }
        } catch (ex: Exception) {
            logger.e(tag, "Error while retrieving the JWT", ex)
        }
        return result
    }

    /**
     * Save JWT
     *
     * @param jwt String?
     * @return Unit
     */
    override suspend fun setJWT(jwt: String?) {
        saveString(PreferencesKeys.JWT, jwt)
        logger.i(tag, "JWT ${if (jwt != null) "saved" else "cleared"} successfully")
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                        STPT                                          /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve STPT
     *
     * @return String?
     */
    override suspend fun getSTPT(): String? {
        var result: String? = null
        try {
            // Retrieve STPT
            val stpt = getString(PreferencesKeys.STPT)
            if (!stpt.isNullOrEmpty()) {
                // Retrieve payload
                val parts = stpt.split(".")
                if (parts.size == 3) {
                    // Retrieve expiration time
                    val payloadJson = String(Base64.decode(parts[1], Base64.URL_SAFE))
                    val payload = JSONObject(payloadJson)
                    val exp = payload.optLong("exp", 0)
                    if (exp != 0L) {
                        // Check whether STPT is expired (or expire in less than 10 seconds)
                        if (exp * 1000 > System.currentTimeMillis() + 10000) {
                            // Return STPT if still valid
                            result = stpt
                            logger.i(tag, "STPT retrieved successfully")
                        } else {
                            logger.i(tag, "STPT expired")
                        }
                    }
                }
            }
        } catch (ex: Exception) {
            logger.e(tag, "Error while retrieving the STPT", ex)
        }
        return result
    }

    /**
     * Save STPT
     *
     * @param stpt String?
     * @return Unit
     */
    override suspend fun setSTPT(stpt: String?) {
        saveString(PreferencesKeys.STPT, stpt)
        logger.i(tag, "STPT ${if (stpt != null) "saved" else "cleared"} successfully")
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                   REFRESH TOKEN                                      /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve refresh token
     *
     * @return String?
     */
    override suspend fun getRefreshToken(): String? {
        var result: String? = null
        try {
            // Retrieve refresh token
            val refreshToken = getString(PreferencesKeys.REFRESH_TOKEN)
            if (!refreshToken.isNullOrEmpty()) {
                // Retrieve expiration time
                val refreshExpiryStr = getLong(PreferencesKeys.REFRESH_EXPIRY)
                val refreshExpiry = try {
                    refreshExpiryStr
                } catch (_: NumberFormatException) {
                    System.currentTimeMillis()
                }
                // Check whether refresh token is expired (or expire in less than 10 seconds)
                if (refreshExpiry > System.currentTimeMillis() + 10000) {
                    // Return refresh token if still valid
                    result = refreshToken
                    logger.i(tag, "Refresh token retrieved successfully")
                } else {
                    logger.i(tag, "Refresh token expired")
                }
            }
        } catch (ex: Exception) {
            logger.e(tag, "Error while retrieving the refresh token", ex)
        }
        return result
    }

    /**
     * Save refresh token
     *
     * @param refreshToken String?
     * @return Unit
     */
    override suspend fun setRefreshToken(refreshToken: String?) {
        if (refreshToken == null) {
            // Remove token if null
            saveString(PreferencesKeys.REFRESH_TOKEN, null)
            // Also remove expiration time
            context.dataStore.edit { preferences ->
                preferences.remove(PreferencesKeys.REFRESH_EXPIRY)
            }
            logger.i(tag, "Refresh token cleared successfully")
        } else {
            // Compute expiration time (one month later)
            val instant = Instant.ofEpochMilli(System.currentTimeMillis())
            val localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault())
            val newLocalDateTime = localDateTime.plus(1, ChronoUnit.MONTHS)
            val newInstant = newLocalDateTime.atZone(ZoneId.systemDefault()).toInstant()
            val refreshExpiry = newInstant.toEpochMilli()
            // Save refresh token
            saveString(PreferencesKeys.REFRESH_TOKEN, refreshToken)
            // Save expiration time
            saveLong(PreferencesKeys.REFRESH_EXPIRY, refreshExpiry)
            logger.i(tag, "Refresh token saved successfully")
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                            GEOLOCATION PERMISSION                                    /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve geolocation permission
     *
     * @return Boolean
     */
    override suspend fun getGeoLocPermission(): Boolean {
        val geoLocPermission = getBoolean(PreferencesKeys.GEO_LOC_PERMISSION)
        logger.i(tag, "Geolocation permission retrieved successfully : $geoLocPermission")
        return geoLocPermission
    }

    /**
     * Save geolocation permission
     *
     * @param hasPermission Boolean
     * @return Unit
     */
    override suspend fun setGeoLocPermission(hasPermission: Boolean) {
        saveBoolean(PreferencesKeys.GEO_LOC_PERMISSION, hasPermission)
        logger.i(tag, "Geolocation permission ${if (hasPermission) "granted" else "denied"}")
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                       NAME                                           /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve name
     *
     * @return String
     */
    override suspend fun getName(): String {
        val name = getString(PreferencesKeys.NAME) ?: "Unknown"
        logger.i(tag, "Name retrieved successfully : $name")
        return name
    }

    /**
     * Save name
     *
     * @param name String?
     * @return Unit
     */
    override suspend fun setName(name: String?) {
        saveString(PreferencesKeys.NAME, name)
        logger.i(tag, "Name ${if (name != null) "saved" else "cleared"} successfully")
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                       EMAIL                                          /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve email
     *
     * @return String
     */
    override suspend fun getEmail(): String {
        val email = getString(PreferencesKeys.EMAIL) ?: "Unknown"
        logger.i(tag, "Email retrieved successfully : $email")
        return email
    }

    /**
     * Save email
     *
     * @param email String?
     * @return Unit
     */
    override suspend fun setEmail(email: String?) {
        saveString(PreferencesKeys.EMAIL, email)
        logger.i(tag, "Email ${if (email != null) "saved" else "cleared"} successfully")
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                        ROLE                                          /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Retrieve user's role
     *
     * @return Boolean
     */
    override suspend fun isTouristOffice(): Boolean {
        val isTouristOffice = getBoolean(PreferencesKeys.ROLE)
        if (isTouristOffice) {
            logger.i(tag, "Role retrieved successfully : Tourist office")
        } else {
            logger.i(tag, "Role retrieved successfully : Standard user")
        }
        return isTouristOffice
    }

    /**
     * Save user's role
     *
     * @param isTouristOffice Boolean
     * @return Unit
     */
    override suspend fun setRole(isTouristOffice: Boolean) {
        saveBoolean(PreferencesKeys.ROLE, isTouristOffice)
        if (isTouristOffice) {
            logger.i(tag, "Role saved successfully : Tourist office")
        } else {
            logger.i(tag, "Role saved successfully : Standard user")
        }
    }
}
