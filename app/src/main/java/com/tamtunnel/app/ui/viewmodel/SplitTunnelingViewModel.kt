package com.tamtunnel.app.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tamtunnel.app.database.dao.AppRuleDao
import com.tamtunnel.app.database.entity.AppRuleEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AppInfo(
    val packageName: String,
    val appName: String,
    val isExcluded: Boolean
)

@HiltViewModel
class SplitTunnelingViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val appRuleDao: AppRuleDao
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val installedApps = context.packageManager
        .getInstalledApplications(0)

    private val bypassRules = appRuleDao.getBypassApps()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val apps: StateFlow<List<AppInfo>> = combine(
        bypassRules,
        _searchQuery
    ) { rules, query ->
        val excludedPackages = rules.map { it.packageName }.toSet()
        val pm = context.packageManager
        installedApps
            .map { info ->
                AppInfo(
                    packageName = info.packageName,
                    appName = pm.getApplicationLabel(info).toString(),
                    isExcluded = info.packageName in excludedPackages
                )
            }
            .filter { app ->
                query.isBlank() ||
                    app.appName.contains(query, ignoreCase = true) ||
                    app.packageName.contains(query, ignoreCase = true)
            }
            .sortedBy { it.appName.lowercase() }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleApp(packageName: String, exclude: Boolean) {
        viewModelScope.launch {
            if (exclude) {
                appRuleDao.insert(AppRuleEntity(packageName = packageName, bypassVpn = true))
            } else {
                appRuleDao.deleteByPackage(packageName)
            }
        }
    }

    fun getBypassPackages(): List<String> {
        return bypassRules.value.map { it.packageName }
    }
}
