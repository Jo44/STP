package fr.stp.domain.state

/**
 * Authentication state interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IAuthState {
    /**
     * Authentication required
     */
    fun require()
}
