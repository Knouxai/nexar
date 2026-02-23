package com.knoux.artstudio.di

import androidx.room.Room
import com.knoux.artstudio.data.local.KnouxDatabase
import com.knoux.artstudio.data.repository.ProjectRepositoryImpl
import com.knoux.artstudio.domain.repository.ProjectRepository
import com.knoux.artstudio.security.BiometricManager
import com.knoux.artstudio.security.EncryptionManager
import com.knoux.artstudio.ai.AICore
import com.knoux.artstudio.media.CanvasEngine
import com.knoux.artstudio.media.VideoEngine
import com.knoux.artstudio.presentation.screens.home.HomeViewModel
import com.knoux.artstudio.presentation.screens.photo.PhotoEditorViewModel
import com.knoux.artstudio.presentation.screens.video.VideoEditorViewModel
import com.knoux.artstudio.util.UserPreferences
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // Local Database
    single {
        Room.databaseBuilder(
            androidContext(),
            KnouxDatabase::class.java,
            "knoux_studio.db"
        ).build()
    }
    single { get<KnouxDatabase>().projectDao() }
    
    // Preferences & Security
    single { UserPreferences(androidContext()) }
    single { EncryptionManager(androidContext()) }
    single { BiometricManager(androidContext()) }
    
    // Engines
    single { AICore(androidContext()) }
    single { CanvasEngine(androidContext()) }
    single { VideoEngine(androidContext()) }
    
    // Repositories
    single<ProjectRepository> { ProjectRepositoryImpl(get(), get()) }
    
    // ViewModels
    viewModel { HomeViewModel(get(), get()) }
    viewModel { PhotoEditorViewModel(get(), get(), get()) }
    viewModel { VideoEditorViewModel(get(), get(), get()) }
}
