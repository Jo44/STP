package fr.stp.di

import com.google.gson.GsonBuilder
import fr.stp.R
import fr.stp.data.datasource.impl.AuthDatasource
import fr.stp.data.datasource.impl.BugReportDatasource
import fr.stp.data.datasource.impl.PlaceDatasource
import fr.stp.data.datasource.impl.PlacelistDatasource
import fr.stp.data.datasource.inter.IAuthDatasource
import fr.stp.data.datasource.inter.IBugReportDatasource
import fr.stp.data.datasource.inter.IPlaceDatasource
import fr.stp.data.datasource.inter.IPlacelistDatasource
import fr.stp.data.interceptor.AuthInterceptor
import fr.stp.data.model.APIErrorMapper
import fr.stp.data.model.IAPIErrorMapper
import fr.stp.data.platform.GeoLocPermission
import fr.stp.data.platform.GoogleAuthGateway
import fr.stp.data.platform.Logger
import fr.stp.data.platform.QuotaLimits
import fr.stp.data.platform.StringProvider
import fr.stp.data.platform.UserPreference
import fr.stp.data.repository.AuthRepository
import fr.stp.data.repository.BugReportRepository
import fr.stp.data.repository.PlaceRepository
import fr.stp.data.repository.PlacelistRepository
import fr.stp.data.service.APIService
import fr.stp.data.service.CryptoService
import fr.stp.data.service.GeoLocService
import fr.stp.data.service.GoogleAuthService
import fr.stp.data.service.IAPIEndpoints
import fr.stp.data.service.IAPIService
import fr.stp.data.service.IGoogleAuthService
import fr.stp.data.service.LogCollector
import fr.stp.domain.platform.IGeoLocPermission
import fr.stp.domain.platform.IGoogleAuthGateway
import fr.stp.domain.platform.ILogger
import fr.stp.domain.platform.IQuotaLimits
import fr.stp.domain.platform.IStringProvider
import fr.stp.domain.platform.IUserPreference
import fr.stp.domain.repository.IAuthRepository
import fr.stp.domain.repository.IBugReportRepository
import fr.stp.domain.repository.IPlaceRepository
import fr.stp.domain.repository.IPlacelistRepository
import fr.stp.domain.service.FormValidator
import fr.stp.domain.service.ICryptoService
import fr.stp.domain.service.IFormValidator
import fr.stp.domain.service.IGeoLocService
import fr.stp.domain.service.ILogCollector
import fr.stp.domain.state.IAuthState
import fr.stp.domain.usecase.auth.CheckAPIStateUC
import fr.stp.domain.usecase.auth.CheckUserAuthUC
import fr.stp.domain.usecase.auth.ClassicalLogInUC
import fr.stp.domain.usecase.auth.GetProfileInfoUC
import fr.stp.domain.usecase.auth.GoogleLogInUC
import fr.stp.domain.usecase.auth.LogOutUC
import fr.stp.domain.usecase.auth.SignUpUC
import fr.stp.domain.usecase.bugreport.SubmitBugReportUC
import fr.stp.domain.usecase.geoloc.CheckGeoLocPermissionUC
import fr.stp.domain.usecase.place.AddCommentToPlaceUC
import fr.stp.domain.usecase.place.AddPhotoToPlaceUC
import fr.stp.domain.usecase.place.AddPlaceUC
import fr.stp.domain.usecase.place.CanAddCommentToPlaceUC
import fr.stp.domain.usecase.place.CanAddPhotoToPlaceUC
import fr.stp.domain.usecase.place.CanAddPlaceUC
import fr.stp.domain.usecase.place.DeletePlaceUC
import fr.stp.domain.usecase.place.GetAllPlacesUC
import fr.stp.domain.usecase.place.GetPlaceUC
import fr.stp.domain.usecase.place.UpdatePlaceUC
import fr.stp.domain.usecase.placelist.AddCommentToPlacelistUC
import fr.stp.domain.usecase.placelist.AddPlaceToPlacelistUC
import fr.stp.domain.usecase.placelist.AddPlacelistUC
import fr.stp.domain.usecase.placelist.CanAddCommentToPlacelistUC
import fr.stp.domain.usecase.placelist.CanAddPlaceToPlacelistUC
import fr.stp.domain.usecase.placelist.CanAddPlacelistUC
import fr.stp.domain.usecase.placelist.DeletePlacelistUC
import fr.stp.domain.usecase.placelist.GetAllPlacelistsUC
import fr.stp.domain.usecase.placelist.GetPlacelistUC
import fr.stp.domain.usecase.placelist.UpdatePlacelistUC
import fr.stp.presentation.feature.aroundme.AroundMeViewModel
import fr.stp.presentation.feature.auth.AuthState
import fr.stp.presentation.feature.auth.login.LogInViewModel
import fr.stp.presentation.feature.auth.signup.SignUpViewModel
import fr.stp.presentation.feature.collection.CollectionViewModel
import fr.stp.presentation.feature.community.CommunityViewModel
import fr.stp.presentation.feature.offline.OfflineViewModel
import fr.stp.presentation.feature.profile.ProfileViewModel
import fr.stp.presentation.feature.profile.bugreport.BugReportViewModel
import fr.stp.presentation.feature.splash.SplashViewModel
import okhttp3.OkHttpClient
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Application modules (Koin dependency graph)
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
val AppModules = module {
    // Tools & services
    single {
        GsonBuilder()
            .serializeNulls()
            .create()
    }
    single<IAuthState> { AuthState }
    singleOf(::Logger) { bind<ILogger>() }
    singleOf(::UserPreference) { bind<IUserPreference>() }
    singleOf(::APIErrorMapper) { bind<IAPIErrorMapper>() }
    singleOf(::CryptoService) { bind<ICryptoService>() }
    singleOf(::FormValidator) { bind<IFormValidator>() }
    singleOf(::GeoLocPermission) { bind<IGeoLocPermission>() }
    singleOf(::GeoLocService) { bind<IGeoLocService>() }
    singleOf(::GoogleAuthGateway) { bind<IGoogleAuthGateway>() }
    singleOf(::GoogleAuthService) { bind<IGoogleAuthService>() }
    singleOf(::LogCollector) { bind<ILogCollector>() }
    singleOf(::QuotaLimits) { bind<IQuotaLimits>() }
    singleOf(::StringProvider) { bind<IStringProvider>() }

    // Temporary HTTP client
    single(qualifier = named("tempHTTPClient")) {
        OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)
            .build()
    }

    // Temporary Retrofit client
    single<IAPIEndpoints>(qualifier = named("tempRetrofitClient")) {
        // Build Retrofit with temporary HTTP client
        val retrofit = Retrofit.Builder()
            .baseUrl(androidContext().getString(R.string.api_url))
            .addConverterFactory(GsonConverterFactory.create(get()))
            .client(get(qualifier = named("tempHTTPClient")))
            .build()
        // Create temporary IAPIEndpoints instance
        retrofit.create(IAPIEndpoints::class.java)
    }

    // Temporary APIService
    single<IAPIService>(qualifier = named("tempAPIService")) {
        APIService(
            context = androidContext(),
            apiErrorMapper = get(),
            logger = get()
        )
    }

    // Temporary authentication datasource
    single<IAuthDatasource>(qualifier = named("tempAuthDataSource")) {
        AuthDatasource(
            endpoint = get(qualifier = named("tempRetrofitClient")),
            service = get(qualifier = named("tempAPIService"))
        )
    }

    // Temporary authentication repository
    single<IAuthRepository>(qualifier = named("tempAuthRepository")) {
        AuthRepository(
            authDataSource = get(qualifier = named("tempAuthDataSource")),
            logger = get()
        )
    }

    // Authentication interceptor
    single {
        AuthInterceptor(
            authState = get(),
            authRepository = get(qualifier = named("tempAuthRepository")),
            userPreference = get(),
            logger = get()
        )
    }

    // Production HTTP client
    single(qualifier = named("authenticatedHttpClient")) {
        OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)
            // Add authentication interceptor
            .addInterceptor(get<AuthInterceptor>())
            .build()
    }

    // Production Retrofit client
    single<IAPIEndpoints> {
        // Build Retrofit with authenticated HTTP client
        val retrofit = Retrofit.Builder()
            .baseUrl(androidContext().getString(R.string.api_url))
            .addConverterFactory(GsonConverterFactory.create(get()))
            .client(get(qualifier = named("authenticatedHttpClient")))
            .build()
        // Create IAPIEndpoints instance
        retrofit.create(IAPIEndpoints::class.java)
    }

    // Production APIService
    singleOf(::APIService) { bind<IAPIService>() }

    // Datasources
    singleOf(::AuthDatasource) { bind<IAuthDatasource>() }
    singleOf(::BugReportDatasource) { bind<IBugReportDatasource>() }
    singleOf(::PlaceDatasource) { bind<IPlaceDatasource>() }
    singleOf(::PlacelistDatasource) { bind<IPlacelistDatasource>() }

    // Repositories
    singleOf(::AuthRepository) { bind<IAuthRepository>() }
    singleOf(::BugReportRepository) { bind<IBugReportRepository>() }
    singleOf(::PlaceRepository) { bind<IPlaceRepository>() }
    singleOf(::PlacelistRepository) { bind<IPlacelistRepository>() }

    // Authentication use-cases
    singleOf(::CheckAPIStateUC)
    singleOf(::CheckUserAuthUC)
    singleOf(::ClassicalLogInUC)
    singleOf(::GetProfileInfoUC)
    singleOf(::GoogleLogInUC)
    singleOf(::LogOutUC)
    singleOf(::SignUpUC)

    // Bug report use-case
    singleOf(::SubmitBugReportUC)

    // Geolocation use-case
    singleOf(::CheckGeoLocPermissionUC)

    // Place use-cases
    singleOf(::GetAllPlacesUC)
    singleOf(::GetPlaceUC)
    singleOf(::CanAddPlaceUC)
    singleOf(::AddPlaceUC)
    singleOf(::UpdatePlaceUC)
    singleOf(::DeletePlaceUC)
    singleOf(::CanAddCommentToPlaceUC)
    singleOf(::AddCommentToPlaceUC)
    singleOf(::CanAddPhotoToPlaceUC)
    singleOf(::AddPhotoToPlaceUC)

    // Placelist use-cases
    singleOf(::GetAllPlacelistsUC)
    singleOf(::GetPlacelistUC)
    singleOf(::CanAddPlacelistUC)
    singleOf(::AddPlacelistUC)
    singleOf(::UpdatePlacelistUC)
    singleOf(::DeletePlacelistUC)
    singleOf(::CanAddCommentToPlacelistUC)
    singleOf(::AddCommentToPlacelistUC)
    singleOf(::CanAddPlaceToPlacelistUC)
    singleOf(::AddPlaceToPlacelistUC)

    // ViewModels
    viewModelOf(::SplashViewModel)
    viewModelOf(::OfflineViewModel)
    viewModelOf(::LogInViewModel)
    viewModelOf(::SignUpViewModel)
    viewModelOf(::AroundMeViewModel)
    viewModelOf(::CollectionViewModel)
    viewModelOf(::CommunityViewModel)
    viewModelOf(::ProfileViewModel)
    viewModelOf(::BugReportViewModel)
}
