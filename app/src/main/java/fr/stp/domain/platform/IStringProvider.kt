package fr.stp.domain.platform

/**
 * String provider interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IStringProvider {
    /**
     * Already associated exception message
     *
     * @return String
     */
    fun alreadyAssociated(): String

    /**
     * Already commented place exception message
     *
     * @return String
     */
    fun alreadyCommentedPlace(): String

    /**
     * Already commented placelist exception message
     *
     * @return String
     */
    fun alreadyCommentedPlacelist(): String

    /**
     * Already exist user exception message
     *
     * @return String
     */
    fun alreadyExistUser(): String

    /**
     * Functional error exception message
     *
     * @return String
     */
    fun functionalError(): String

    /**
     * Invalid request exception message
     *
     * @return String
     */
    fun invalidRequest(): String

    /**
     * Invalid token exception message
     *
     * @return String
     */
    fun invalidToken(): String

    /**
     * Max photo limit exception message
     *
     * @param limit Int
     * @return String
     */
    fun maxPhoto(limit: Int): String

    /**
     * Max place by placelist limit exception message
     *
     * @param limit Int
     * @return String
     */
    fun maxPlaceByPlacelist(limit: Int): String

    /**
     * Max place limit exception message
     *
     * @param limit Int
     * @return String
     */
    fun maxPlace(limit: Int): String

    /**
     * Max placelist limit exception message
     *
     * @param limit Int
     * @return String
     */
    fun maxPlacelist(limit: Int): String

    /**
     * Not associated exception message
     *
     * @return String
     */
    fun notAssociated(): String

    /**
     * Not exist comment exception message
     *
     * @return String
     */
    fun notExistComment(): String

    /**
     * Not exist photo exception message
     *
     * @return String
     */
    fun notExistPhoto(): String

    /**
     * Not exist place exception message
     *
     * @return String
     */
    fun notExistPlace(): String

    /**
     * Not exist placelist exception message
     *
     * @return String
     */
    fun notExistPlacelist(): String

    /**
     * Not exist user exception message
     *
     * @return String
     */
    fun notExistUser(): String

    /**
     * Restricted access exception message
     *
     * @return String
     */
    fun restrictedAccess(): String

    /**
     * Technical error exception message
     *
     * @return String
     */
    fun technicalError(): String

    /**
     * Timeout exception message
     *
     * @return String
     */
    fun timeout(): String

    /**
     * Unavailable exception message
     *
     * @return String
     */
    fun unavailable(): String

    /**
     * Unknown error exception message
     *
     * @return String
     */
    fun unknownError(): String

    /**
     * Unrecognized user exception message
     *
     * @return String
     */
    fun unrecognizedUser(): String

    /**
     * Connected message
     *
     * @param userName String
     * @return String
     */
    fun connected(userName: String): String

    /**
     * Bug report success message
     *
     * @return String
     */
    fun bugReportSuccess(): String

    /**
     * Google login canceled message
     *
     * @return String
     */
    fun loginGoogleCanceled(): String

    /**
     * Google login not available message
     *
     * @return String
     */
    fun loginGoogleNotAvailable(): String

    /**
     * Google login failed message
     *
     * @return String
     */
    fun loginGoogleFailed(): String

    /**
     * Offline error message
     *
     * @return String
     */
    fun offlineError(): String
}
