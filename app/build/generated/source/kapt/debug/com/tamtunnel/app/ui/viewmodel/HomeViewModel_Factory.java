package com.tamtunnel.app.ui.viewmodel;

import com.tamtunnel.app.database.dao.AppRuleDao;
import com.tamtunnel.app.repository.ServerRepository;
import com.tamtunnel.app.utils.PreferencesManager;
import com.tamtunnel.app.vpn.VpnConnectionManager;
import com.tamtunnel.app.vpn.VpnStateManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<ServerRepository> serverRepositoryProvider;

  private final Provider<VpnConnectionManager> vpnConnectionManagerProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  private final Provider<VpnStateManager> vpnStateManagerProvider;

  private final Provider<AppRuleDao> appRuleDaoProvider;

  public HomeViewModel_Factory(Provider<ServerRepository> serverRepositoryProvider,
      Provider<VpnConnectionManager> vpnConnectionManagerProvider,
      Provider<PreferencesManager> preferencesManagerProvider,
      Provider<VpnStateManager> vpnStateManagerProvider, Provider<AppRuleDao> appRuleDaoProvider) {
    this.serverRepositoryProvider = serverRepositoryProvider;
    this.vpnConnectionManagerProvider = vpnConnectionManagerProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
    this.vpnStateManagerProvider = vpnStateManagerProvider;
    this.appRuleDaoProvider = appRuleDaoProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(serverRepositoryProvider.get(), vpnConnectionManagerProvider.get(), preferencesManagerProvider.get(), vpnStateManagerProvider.get(), appRuleDaoProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<ServerRepository> serverRepositoryProvider,
      Provider<VpnConnectionManager> vpnConnectionManagerProvider,
      Provider<PreferencesManager> preferencesManagerProvider,
      Provider<VpnStateManager> vpnStateManagerProvider, Provider<AppRuleDao> appRuleDaoProvider) {
    return new HomeViewModel_Factory(serverRepositoryProvider, vpnConnectionManagerProvider, preferencesManagerProvider, vpnStateManagerProvider, appRuleDaoProvider);
  }

  public static HomeViewModel newInstance(ServerRepository serverRepository,
      VpnConnectionManager vpnConnectionManager, PreferencesManager preferencesManager,
      VpnStateManager vpnStateManager, AppRuleDao appRuleDao) {
    return new HomeViewModel(serverRepository, vpnConnectionManager, preferencesManager, vpnStateManager, appRuleDao);
  }
}
