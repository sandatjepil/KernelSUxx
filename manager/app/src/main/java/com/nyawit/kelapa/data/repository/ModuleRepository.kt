package com.nyawit.kelapa.data.repository

import com.nyawit.kelapa.data.model.Module
import com.nyawit.kelapa.data.model.ModuleUpdateInfo

interface ModuleRepository {
    suspend fun getModules(): Result<List<Module>>
    suspend fun checkUpdate(module: Module): Result<ModuleUpdateInfo>
}
