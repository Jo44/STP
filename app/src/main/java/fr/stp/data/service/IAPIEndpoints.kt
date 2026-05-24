package fr.stp.data.service

import fr.stp.data.model.dto.auth.APIStateDTO
import fr.stp.data.model.dto.auth.LogInDTO
import fr.stp.data.model.dto.auth.SignUpDTO
import fr.stp.data.model.dto.auth.TokenDTO
import fr.stp.data.model.dto.auth.UserDTO
import fr.stp.data.model.dto.bugreport.BugReportDTO
import fr.stp.data.model.dto.resource.CommentDTO
import fr.stp.data.model.dto.resource.CountDTO
import fr.stp.data.model.dto.resource.PhotoDTO
import fr.stp.data.model.dto.resource.PlaceDTO
import fr.stp.data.model.dto.resource.PlacelistDTO
import fr.stp.domain.model.miscellaneous.EntityCategory
import fr.stp.domain.model.miscellaneous.EntityType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path

/**
 * API endpoints interface
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
interface IAPIEndpoints {
    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                   AUTHENTICATION                                     /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Get API state
     *
     * @return Response<APIStateDTO>
     */
    @GET("auth/state")
    suspend fun getState(): Response<APIStateDTO>

    /**
     * User signup
     *
     * @param signUpDTO SignUpDTO
     * @return Response<UserDTO>
     */
    @POST("auth/signup")
    suspend fun signup(
        @Body signUpDTO: SignUpDTO
    ): Response<UserDTO>

    /**
     * User login
     *
     * @param logInDTO LogInDTO
     * @return Response<UserDTO>
     */
    @POST("auth/login")
    suspend fun login(
        @Body logInDTO: LogInDTO
    ): Response<UserDTO>

    /**
     * Refresh STPT
     *
     * @param tokenDTO TokenDTO
     * @return Response<TokenDTO>
     */
    @POST("auth/refresh-stpt")
    suspend fun refreshSTPT(
        @Body tokenDTO: TokenDTO
    ): Response<TokenDTO>

    /**
     * Refresh JWT
     *
     * @param tokenDTO TokenDTO
     * @return Response<TokenDTO>
     */
    @POST("auth/refresh-jwt")
    suspend fun refreshJWT(
        @Body tokenDTO: TokenDTO
    ): Response<TokenDTO>

    /**
     * User logout
     *
     * @param tokenDTO TokenDTO
     * @return Response<UserDTO>
     */
    @POST("auth/logout")
    suspend fun logout(
        @Body tokenDTO: TokenDTO
    ): Response<UserDTO>

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                     BUG REPORT                                       /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Send bug report
     *
     * @param logFile MultipartBody.Part
     * @param description RequestBody
     * @return Response<BugReportDTO>
     */
    @Multipart
    @POST("bug-report")
    suspend fun sendBugReport(
        @Part logFile: MultipartBody.Part,
        @Part("description") description: RequestBody
    ): Response<BugReportDTO>

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                        PLACE                                         /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Get all places (according to parameters)
     *
     * @param mine Boolean
     * @param category EntityCategory
     * @param type EntityType
     * @param fromLat Double
     * @param toLat Double
     * @param fromLong Double
     * @param toLong Double
     * @return Response<List<PlaceDTO>>
     */
    @GET("place/list/{mine}/{category}/{type}/{fromLat}/{toLat}/{fromLong}/{toLong}")
    suspend fun getPlaces(
        @Path("mine") mine: Boolean,
        @Path("category") category: EntityCategory,
        @Path("type") type: EntityType,
        @Path("fromLat") fromLat: Double,
        @Path("toLat") toLat: Double,
        @Path("fromLong") fromLong: Double,
        @Path("toLong") toLong: Double
    ): Response<List<PlaceDTO>>

    /**
     * Get the place
     *
     * @param placeId Int
     * @return Response<PlaceDTO>
     */
    @GET("place/{placeId}")
    suspend fun getPlace(
        @Path("placeId") placeId: Int
    ): Response<PlaceDTO>

    /**
     * Count owner places
     *
     * @return Response<CountDTO>
     */
    @GET("place/count")
    suspend fun countOwnerPlaces(): Response<CountDTO>

    /**
     * Add the place
     *
     * @param placeDTO PlaceDTO
     * @return Response<PlaceDTO>
     */
    @POST("place")
    suspend fun addPlace(
        @Body placeDTO: PlaceDTO
    ): Response<PlaceDTO>

    /**
     * Update the place
     *
     * @param placeDTO PlaceDTO
     * @return Response<PlaceDTO>
     */
    @PUT("place")
    suspend fun updatePlace(
        @Body placeDTO: PlaceDTO
    ): Response<PlaceDTO>

    /**
     * Delete the place
     *
     * @param placeId Int
     * @return Response<PlaceDTO>
     */
    @DELETE("place/{placeId}")
    suspend fun deletePlace(
        @Path("placeId") placeId: Int
    ): Response<PlaceDTO>

    /**
     * Get all comments from the place
     *
     * @param placeId Int
     * @return Response<List<CommentDTO>>
     */
    @GET("place/comments/list/{placeId}")
    suspend fun getCommentsFromPlace(
        @Path("placeId") placeId: Int
    ): Response<List<CommentDTO>>

    /**
     * Count owner comment from the place
     *
     * @param placeId Int
     * @return Response<CountDTO>
     */
    @GET("place/comments/count/{placeId}")
    suspend fun countOwnerCommentFromPlace(
        @Path("placeId") placeId: Int
    ): Response<CountDTO>

    /**
     * Add the comment to the place
     *
     * @param placeId Int
     * @param commentDTO CommentDTO
     * @return Response<CommentDTO>
     */
    @POST("place/comment/{placeId}")
    suspend fun addCommentToPlace(
        @Path("placeId") placeId: Int,
        @Body commentDTO: CommentDTO
    ): Response<CommentDTO>

    /**
     * Delete the comment from the place
     *
     * @param placeId Int
     * @param commentDTO CommentDTO
     * @return Response<CommentDTO>
     */
    @DELETE("place/comment/{placeId}")
    suspend fun deleteCommentFromPlace(
        @Path("placeId") placeId: Int,
        @Body commentDTO: CommentDTO
    ): Response<CommentDTO>

    /**
     * Get all photos from the place
     *
     * @param placeId Int
     * @return Response<List<PhotoDTO>>
     */
    @GET("place/photos/list/{placeId}")
    suspend fun getPhotosFromPlace(
        @Path("placeId") placeId: Int
    ): Response<List<PhotoDTO>>

    /**
     * Count all photos from the place
     *
     * @param placeId Int
     * @return Response<CountDTO>
     */
    @GET("place/photos/count/{placeId}")
    suspend fun countPhotosFromPlace(
        @Path("placeId") placeId: Int
    ): Response<CountDTO>

    /**
     * Add the photo to the place
     *
     * @param placeId Int
     * @param photoDTO PhotoDTO
     * @return Response<PhotoDTO>
     */
    @POST("place/photo/{placeId}")
    suspend fun addPhotoToPlace(
        @Path("placeId") placeId: Int,
        @Body photoDTO: PhotoDTO
    ): Response<PhotoDTO>

    /**
     * Delete the photo from the place
     *
     * @param placeId Int
     * @param photoDTO PhotoDTO
     * @return Response<PhotoDTO>
     */
    @DELETE("place/photo/{placeId}")
    suspend fun deletePhotoFromPlace(
        @Path("placeId") placeId: Int,
        @Body photoDTO: PhotoDTO
    ): Response<PhotoDTO>

    ////////////////////////////////////////////////////////////////////////////////////////////////
    /////                                      PLACELIST                                       /////
    ////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Get all placelists (according to parameters)
     *
     * @param mine Boolean
     * @param category EntityCategory
     * @param type EntityType
     * @return Response<List<PlacelistDTO>>
     */
    @GET("placelist/list/{mine}/{category}/{type}")
    suspend fun getPlacelists(
        @Path("mine") mine: Boolean,
        @Path("category") category: EntityCategory,
        @Path("type") type: EntityType
    ): Response<List<PlacelistDTO>>

    /**
     * Get the placelist
     *
     * @param placelistId Int
     * @return Response<PlacelistDTO>
     */
    @GET("placelist/{placelistId}")
    suspend fun getPlacelist(
        @Path("placelistId") placelistId: Int
    ): Response<PlacelistDTO>

    /**
     * Count owner placelists
     *
     * @return Response<CountDTO>
     */
    @GET("placelist/count")
    suspend fun countOwnerPlacelists(): Response<CountDTO>

    /**
     * Add the placelist
     *
     * @param placelistDTO PlacelistDTO
     * @return Response<PlacelistDTO>
     */
    @POST("placelist")
    suspend fun addPlacelist(
        @Body placelistDTO: PlacelistDTO
    ): Response<PlacelistDTO>

    /**
     * Update the placelist
     *
     * @param placelistDTO PlacelistDTO
     * @return Response<PlacelistDTO>
     */
    @PUT("placelist")
    suspend fun updatePlacelist(
        @Body placelistDTO: PlacelistDTO
    ): Response<PlacelistDTO>

    /**
     * Delete the placelist
     *
     * @param placelistId Int
     * @return Response<PlacelistDTO>
     */
    @DELETE("placelist/{placelistId}")
    suspend fun deletePlacelist(
        @Path("placelistId") placelistId: Int
    ): Response<PlacelistDTO>

    /**
     * Get all comments from the placelist
     *
     * @param placelistId Int
     * @return Response<List<CommentDTO>>
     */
    @GET("placelist/comments/list/{placelistId}")
    suspend fun getCommentsFromPlacelist(
        @Path("placelistId") placelistId: Int
    ): Response<List<CommentDTO>>

    /**
     * Count owner comment from the placelist
     *
     * @param placelistId Int
     * @return Response<CountDTO>
     */
    @GET("placelist/comments/count/{placelistId}")
    suspend fun countOwnerCommentFromPlacelist(
        @Path("placelistId") placelistId: Int
    ): Response<CountDTO>

    /**
     * Add the comment to the placelist
     *
     * @param placelistId Int
     * @param commentDTO CommentDTO
     * @return Response<CommentDTO>
     */
    @POST("placelist/comment/{placelistId}")
    suspend fun addCommentToPlacelist(
        @Path("placelistId") placelistId: Int,
        @Body commentDTO: CommentDTO
    ): Response<CommentDTO>

    /**
     * Delete the comment from the placelist
     *
     * @param placelistId Int
     * @param commentDTO CommentDTO
     * @return Response<CommentDTO>
     */
    @DELETE("placelist/comment/{placelistId}")
    suspend fun deleteCommentFromPlacelist(
        @Path("placelistId") placelistId: Int,
        @Body commentDTO: CommentDTO
    ): Response<CommentDTO>

    /**
     * Count all places in the placelist
     *
     * @param placelistId Int
     * @return Response<CountDTO>
     */
    @GET("placelist/places/count/{placelistId}")
    suspend fun countPlacesInPlacelist(
        @Path("placelistId") placelistId: Int
    ): Response<CountDTO>

    /**
     * Add the place to the placelist
     *
     * @param placelistId Int
     * @param placeId Int
     * @return Response<PlaceDTO>
     */
    @POST("placelist/{placelistId}/place/{placeId}")
    suspend fun addPlaceToPlacelist(
        @Path("placelistId") placelistId: Int,
        @Path("placeId") placeId: Int
    ): Response<PlaceDTO>

    /**
     * Remove the place from the placelist
     *
     * @param placelistId Int
     * @param placeId Int
     * @return Response<PlaceDTO>
     */
    @DELETE("placelist/{placelistId}/place/{placeId}")
    suspend fun removePlaceFromPlacelist(
        @Path("placelistId") placelistId: Int,
        @Path("placeId") placeId: Int
    ): Response<PlaceDTO>
}
