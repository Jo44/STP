package fr.stp.domain.exception

/**
 * Functional exception - Google sign-in canceled
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GoogleSignInCanceledException(override val message: String) : FunctionalException(message)
