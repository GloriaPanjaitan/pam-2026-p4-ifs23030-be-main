package org.delcom.module

import org.delcom.repositories.*
import org.delcom.services.*
import org.koin.dsl.module

val appModule = module {

    // ======================
    // Plant
    // ======================

    single<IPlantRepository> {
        PlantRepository()
    }

    single {
        PlantService(get())
    }

    // ======================
    // Sword
    // ======================

    single<ISwordRepository> {
        SwordRepository()
    }

    single {
        SwordService(get())
    }

    // ======================
    // Profile
    // ======================

    single {
        ProfileService()
    }
}