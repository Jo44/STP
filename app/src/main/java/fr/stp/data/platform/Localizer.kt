package fr.stp.data.platform

import android.content.Context
import fr.stp.R
import fr.stp.domain.platform.ILocalizer

/**
 * Localizer implementation
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class Localizer(
    private val context: Context
) : ILocalizer {

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                       OFFLINE                                        /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Offline error message
     *
     * @return String
     */
    override fun offlineError(): String =
        context.getString(R.string.offline_error)

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                   AUTHENTICATION                                     /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Invalid name message
     *
     * @return String
     */
    override fun invalidName(): String = context.getString(R.string.auth_invalid_name)

    /**
     * Invalid email message
     *
     * @return String
     */
    override fun invalidEmail(): String = context.getString(R.string.auth_invalid_email)

    /**
     * Invalid password message
     *
     * @return String
     */
    override fun invalidPassword(): String = context.getString(R.string.auth_invalid_password)

    /**
     * Invalid encoding message
     *
     * @return String
     */
    override fun invalidEncoding(): String = context.getString(R.string.auth_invalid_encoding)

    /**
     * Mismatch password message
     *
     * @return String
     */
    override fun mismatchPassword(): String = context.getString(R.string.auth_mismatch_password)

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                        LOGIN                                         /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Invalid credentials message
     *
     * @return String
     */
    override fun invalidCredentials(): String =
        context.getString(R.string.login_invalid_credentials)

    /**
     * Google login canceled message
     *
     * @return String
     */
    override fun loginGoogleCanceled(): String =
        context.getString(R.string.login_google_canceled)

    /**
     * Google login failed message
     *
     * @return String
     */
    override fun loginGoogleFailed(): String =
        context.getString(R.string.login_google_failed)

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                        SIGNUP                                        /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    // TODO

    /**
     * Connected message
     *
     * @param userName String
     * @return String
     */
    override fun connected(userName: String): String =
        context.getString(R.string.main_connected, userName)

    /**
     * Bug report success message
     *
     * @return String
     */
    override fun bugReportSuccess(): String =
        context.getString(R.string.bug_report_success_message)

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                     EXCEPTIONS                                       /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Already associated exception message
     *
     * @return String
     */
    override fun alreadyAssociated(): String =
        context.getString(R.string.exception_already_associated)

    /**
     * Already commented place exception message
     *
     * @return String
     */
    override fun alreadyCommentedPlace(): String =
        context.getString(R.string.exception_already_commented_place)

    /**
     * Already commented placelist exception message
     *
     * @return String
     */
    override fun alreadyCommentedPlacelist(): String =
        context.getString(R.string.exception_already_commented_placelist)

    /**
     * Already exist user exception message
     *
     * @return String
     */
    override fun alreadyExistUser(): String =
        context.getString(R.string.exception_already_exist_user)

    /**
     * Functional error exception message
     *
     * @return String
     */
    override fun functionalError(): String = context.getString(R.string.exception_functional)

    /**
     * Invalid request exception message
     *
     * @return String
     */
    override fun invalidRequest(): String = context.getString(R.string.exception_invalid_request)

    /**
     * Invalid token exception message
     *
     * @return String
     */
    override fun invalidToken(): String = context.getString(R.string.exception_invalid_token)

    /**
     * Max photo limit exception message
     *
     * @param limit Int
     * @return String
     */
    override fun maxPhoto(limit: Int): String =
        context.getString(R.string.exception_max_photo, limit)

    /**
     * Max place by placelist limit exception message
     *
     * @param limit Int
     * @return String
     */
    override fun maxPlaceByPlacelist(limit: Int): String =
        context.getString(R.string.exception_max_place_by_placelist, limit)

    /**
     * Max place limit exception message
     *
     * @param limit Int
     * @return String
     */
    override fun maxPlace(limit: Int): String =
        context.getString(R.string.exception_max_place, limit)

    /**
     * Max placelist limit exception message
     *
     * @param limit Int
     * @return String
     */
    override fun maxPlacelist(limit: Int): String =
        context.getString(R.string.exception_max_placelist, limit)

    /**
     * Not associated exception message
     *
     * @return String
     */
    override fun notAssociated(): String = context.getString(R.string.exception_not_associated)

    /**
     * Not exist comment exception message
     *
     * @return String
     */
    override fun notExistComment(): String = context.getString(R.string.exception_not_exist_comment)

    /**
     * Not exist photo exception message
     *
     * @return String
     */
    override fun notExistPhoto(): String = context.getString(R.string.exception_not_exist_photo)

    /**
     * Not exist place exception message
     *
     * @return String
     */
    override fun notExistPlace(): String = context.getString(R.string.exception_not_exist_place)

    /**
     * Not exist placelist exception message
     *
     * @return String
     */
    override fun notExistPlacelist(): String =
        context.getString(R.string.exception_not_exist_placelist)

    /**
     * Not exist user exception message
     *
     * @return String
     */
    override fun notExistUser(): String = context.getString(R.string.exception_not_exist_user)

    /**
     * Restricted access exception message
     *
     * @return String
     */
    override fun restrictedAccess(): String =
        context.getString(R.string.exception_restricted_access)

    /**
     * Technical error exception message
     *
     * @return String
     */
    override fun technicalError(): String = context.getString(R.string.exception_technical)

    /**
     * Timeout exception message
     *
     * @return String
     */
    override fun timeout(): String = context.getString(R.string.exception_timeout)

    /**
     * Unavailable exception message
     *
     * @return String
     */
    override fun unavailable(): String = context.getString(R.string.exception_unavailable)

    /**
     * Unexpected error exception message
     *
     * @return String
     */
    override fun unexpectedError(): String = context.getString(R.string.exception_unexpected)

    /**
     * Unknown error exception message
     *
     * @return String
     */
    override fun unknownError(): String = context.getString(R.string.exception_unknown)
}
