package fr.stp.domain.exception

/**
 * Functional exception - Google sign-in failed
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GoogleSignInFailedException(override val message: String) : FunctionalException(message)
