package com.gongfu.recoverycompanion

import android.app.Application
import android.content.pm.ApplicationInfo
import com.gongfu.recoverycompanion.fixtures.previewLogs
import com.gongfu.recoverycompanion.di.appModule
import com.gongfu.recoverycompanion.logs.data.data_source.LogEntryDao
import com.gongfu.recoverycompanion.logs.data.mappers.toLogEntryEntity
import com.gongfu.recoverycompanion.logs.domain.model.OutcomeType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.koin.android.ext.android.get
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class RecoveryCompanionApp : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@RecoveryCompanionApp)
            androidLogger()
            modules(appModule)
        }

        // demo seeding — debug builds only
        val debuggable = (applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0
        if (!debuggable) return

        val dao = get<LogEntryDao>()

        CoroutineScope(Dispatchers.IO).launch {
            if (dao.getLogs().first().isNotEmpty()) return@launch

            val now = System.currentTimeMillis()
            previewLogs.forEachIndexed { index, log ->
                dao.insertLog(
                    log.copy(
                        id = 0,
                        timestamp = now - index * 6L * 60 * 60 * 1000,
                        outcome = if (index % 3 == 2) OutcomeType.NEUTRAL else log.outcome
                    ).toLogEntryEntity()
                )
            }
        }
    }
}
