package fr.stp

import android.app.Application
import fr.stp.di.AppModules
import fr.stp.domain.service.ILogCollector
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin

/**
 * Save the Place - Android App
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class SaveThePlace : Application() {

    /**
     * Start application
     */
    override fun onCreate() {
        super.onCreate()
        // Start Koin (dependency injection framework)
        startKoin {
            androidContext(this@SaveThePlace)
            modules(AppModules)
        }
        // Initialize log collector
        initializeLogCollector()
    }

    /**
     * Initialize log collector
     */
    private fun initializeLogCollector() {
        val logCollector = GlobalContext.get().get<ILogCollector>()
        logCollector.startCollecting()
        logCollector.cleanupOldLogs()
    }
}
