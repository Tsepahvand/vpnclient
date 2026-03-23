package com.tamtunnel.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.gson.Gson;
import com.tamtunnel.app.config.ConfigParser;
import com.tamtunnel.app.config.ConfigSerializer;
import com.tamtunnel.app.database.AppDatabase;
import com.tamtunnel.app.database.dao.AppRuleDao;
import com.tamtunnel.app.database.dao.ServerDao;
import com.tamtunnel.app.database.dao.SubscriptionDao;
import com.tamtunnel.app.di.AppModule;
import com.tamtunnel.app.di.AppModule_ProvideAppRuleDaoFactory;
import com.tamtunnel.app.di.AppModule_ProvideConfigParserFactory;
import com.tamtunnel.app.di.AppModule_ProvideConfigSerializerFactory;
import com.tamtunnel.app.di.AppModule_ProvideDatabaseFactory;
import com.tamtunnel.app.di.AppModule_ProvideGsonFactory;
import com.tamtunnel.app.di.AppModule_ProvideServerDaoFactory;
import com.tamtunnel.app.di.AppModule_ProvideSubscriptionDaoFactory;
import com.tamtunnel.app.di.AppModule_ProvideSubscriptionParserFactory;
import com.tamtunnel.app.di.AppModule_ProvideXrayConfigGeneratorFactory;
import com.tamtunnel.app.di.AppModule_ProvideXrayProcessManagerFactory;
import com.tamtunnel.app.repository.ServerRepository;
import com.tamtunnel.app.repository.SubscriptionRepository;
import com.tamtunnel.app.subscription.SubscriptionParser;
import com.tamtunnel.app.ui.MainActivity;
import com.tamtunnel.app.ui.MainActivity_MembersInjector;
import com.tamtunnel.app.ui.viewmodel.AppViewModel;
import com.tamtunnel.app.ui.viewmodel.AppViewModel_HiltModules_KeyModule_ProvideFactory;
import com.tamtunnel.app.ui.viewmodel.HomeViewModel;
import com.tamtunnel.app.ui.viewmodel.HomeViewModel_HiltModules_KeyModule_ProvideFactory;
import com.tamtunnel.app.ui.viewmodel.LogsViewModel;
import com.tamtunnel.app.ui.viewmodel.LogsViewModel_HiltModules_KeyModule_ProvideFactory;
import com.tamtunnel.app.ui.viewmodel.ServerEditViewModel;
import com.tamtunnel.app.ui.viewmodel.ServerEditViewModel_HiltModules_KeyModule_ProvideFactory;
import com.tamtunnel.app.ui.viewmodel.ServersViewModel;
import com.tamtunnel.app.ui.viewmodel.ServersViewModel_HiltModules_KeyModule_ProvideFactory;
import com.tamtunnel.app.ui.viewmodel.SettingsViewModel;
import com.tamtunnel.app.ui.viewmodel.SettingsViewModel_HiltModules_KeyModule_ProvideFactory;
import com.tamtunnel.app.ui.viewmodel.SplitTunnelingViewModel;
import com.tamtunnel.app.ui.viewmodel.SplitTunnelingViewModel_HiltModules_KeyModule_ProvideFactory;
import com.tamtunnel.app.ui.viewmodel.SubscriptionViewModel;
import com.tamtunnel.app.ui.viewmodel.SubscriptionViewModel_HiltModules_KeyModule_ProvideFactory;
import com.tamtunnel.app.utils.LogBuffer;
import com.tamtunnel.app.utils.PreferencesManager;
import com.tamtunnel.app.vpn.TAMVpnService;
import com.tamtunnel.app.vpn.TAMVpnService_MembersInjector;
import com.tamtunnel.app.vpn.VpnConnectionManager;
import com.tamtunnel.app.vpn.VpnStateManager;
import com.tamtunnel.app.xray.XrayConfigGenerator;
import com.tamtunnel.app.xray.XrayProcessManager;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.flags.HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.SetBuilder;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class DaggerTAMTunnelApp_HiltComponents_SingletonC {
  private DaggerTAMTunnelApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    /**
     * @deprecated This module is declared, but an instance is not used in the component. This method is a no-op. For more, see https://dagger.dev/unused-modules.
     */
    @Deprecated
    public Builder appModule(AppModule appModule) {
      Preconditions.checkNotNull(appModule);
      return this;
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    /**
     * @deprecated This module is declared, but an instance is not used in the component. This method is a no-op. For more, see https://dagger.dev/unused-modules.
     */
    @Deprecated
    public Builder hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule(
        HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule) {
      Preconditions.checkNotNull(hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule);
      return this;
    }

    public TAMTunnelApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements TAMTunnelApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public TAMTunnelApp_HiltComponents.ActivityRetainedC build() {
      return new ActivityRetainedCImpl(singletonCImpl);
    }
  }

  private static final class ActivityCBuilder implements TAMTunnelApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public TAMTunnelApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements TAMTunnelApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public TAMTunnelApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements TAMTunnelApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public TAMTunnelApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements TAMTunnelApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public TAMTunnelApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements TAMTunnelApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public TAMTunnelApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements TAMTunnelApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public TAMTunnelApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends TAMTunnelApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends TAMTunnelApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends TAMTunnelApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends TAMTunnelApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
      injectMainActivity2(mainActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Set<String> getViewModelKeys() {
      return SetBuilder.<String>newSetBuilder(8).add(AppViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(HomeViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(LogsViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(ServerEditViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(ServersViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(SettingsViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(SplitTunnelingViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(SubscriptionViewModel_HiltModules_KeyModule_ProvideFactory.provide()).build();
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    private MainActivity injectMainActivity2(MainActivity instance) {
      MainActivity_MembersInjector.injectVpnStateManager(instance, singletonCImpl.vpnStateManagerProvider.get());
      return instance;
    }
  }

  private static final class ViewModelCImpl extends TAMTunnelApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AppViewModel> appViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<LogsViewModel> logsViewModelProvider;

    private Provider<ServerEditViewModel> serverEditViewModelProvider;

    private Provider<ServersViewModel> serversViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<SplitTunnelingViewModel> splitTunnelingViewModelProvider;

    private Provider<SubscriptionViewModel> subscriptionViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.appViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.logsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.serverEditViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.serversViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.splitTunnelingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.subscriptionViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
    }

    @Override
    public Map<String, Provider<ViewModel>> getHiltViewModelMap() {
      return MapBuilder.<String, Provider<ViewModel>>newMapBuilder(8).put("com.tamtunnel.app.ui.viewmodel.AppViewModel", ((Provider) appViewModelProvider)).put("com.tamtunnel.app.ui.viewmodel.HomeViewModel", ((Provider) homeViewModelProvider)).put("com.tamtunnel.app.ui.viewmodel.LogsViewModel", ((Provider) logsViewModelProvider)).put("com.tamtunnel.app.ui.viewmodel.ServerEditViewModel", ((Provider) serverEditViewModelProvider)).put("com.tamtunnel.app.ui.viewmodel.ServersViewModel", ((Provider) serversViewModelProvider)).put("com.tamtunnel.app.ui.viewmodel.SettingsViewModel", ((Provider) settingsViewModelProvider)).put("com.tamtunnel.app.ui.viewmodel.SplitTunnelingViewModel", ((Provider) splitTunnelingViewModelProvider)).put("com.tamtunnel.app.ui.viewmodel.SubscriptionViewModel", ((Provider) subscriptionViewModelProvider)).build();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.tamtunnel.app.ui.viewmodel.AppViewModel 
          return (T) new AppViewModel(singletonCImpl.preferencesManagerProvider.get());

          case 1: // com.tamtunnel.app.ui.viewmodel.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.serverRepositoryProvider.get(), singletonCImpl.vpnConnectionManagerProvider.get(), singletonCImpl.preferencesManagerProvider.get(), singletonCImpl.vpnStateManagerProvider.get(), singletonCImpl.provideAppRuleDaoProvider.get());

          case 2: // com.tamtunnel.app.ui.viewmodel.LogsViewModel 
          return (T) new LogsViewModel(singletonCImpl.logBufferProvider.get());

          case 3: // com.tamtunnel.app.ui.viewmodel.ServerEditViewModel 
          return (T) new ServerEditViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.serverRepositoryProvider.get(), singletonCImpl.provideConfigParserProvider.get(), singletonCImpl.provideConfigSerializerProvider.get());

          case 4: // com.tamtunnel.app.ui.viewmodel.ServersViewModel 
          return (T) new ServersViewModel(singletonCImpl.serverRepositoryProvider.get(), singletonCImpl.provideConfigParserProvider.get());

          case 5: // com.tamtunnel.app.ui.viewmodel.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.preferencesManagerProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 6: // com.tamtunnel.app.ui.viewmodel.SplitTunnelingViewModel 
          return (T) new SplitTunnelingViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideAppRuleDaoProvider.get());

          case 7: // com.tamtunnel.app.ui.viewmodel.SubscriptionViewModel 
          return (T) new SubscriptionViewModel(singletonCImpl.subscriptionRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends TAMTunnelApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;

      initialize();

    }

    @SuppressWarnings("unchecked")
    private void initialize() {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends TAMTunnelApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }

    @Override
    public void injectTAMVpnService(TAMVpnService tAMVpnService) {
      injectTAMVpnService2(tAMVpnService);
    }

    private TAMVpnService injectTAMVpnService2(TAMVpnService instance) {
      TAMVpnService_MembersInjector.injectXrayConfigGenerator(instance, singletonCImpl.provideXrayConfigGeneratorProvider.get());
      TAMVpnService_MembersInjector.injectXrayProcessManager(instance, singletonCImpl.provideXrayProcessManagerProvider.get());
      TAMVpnService_MembersInjector.injectConfigSerializer(instance, singletonCImpl.provideConfigSerializerProvider.get());
      TAMVpnService_MembersInjector.injectLogBuffer(instance, singletonCImpl.logBufferProvider.get());
      TAMVpnService_MembersInjector.injectPreferencesManager(instance, singletonCImpl.preferencesManagerProvider.get());
      return instance;
    }
  }

  private static final class SingletonCImpl extends TAMTunnelApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<VpnStateManager> vpnStateManagerProvider;

    private Provider<PreferencesManager> preferencesManagerProvider;

    private Provider<AppDatabase> provideDatabaseProvider;

    private Provider<ServerDao> provideServerDaoProvider;

    private Provider<Gson> provideGsonProvider;

    private Provider<ConfigSerializer> provideConfigSerializerProvider;

    private Provider<ServerRepository> serverRepositoryProvider;

    private Provider<VpnConnectionManager> vpnConnectionManagerProvider;

    private Provider<AppRuleDao> provideAppRuleDaoProvider;

    private Provider<LogBuffer> logBufferProvider;

    private Provider<ConfigParser> provideConfigParserProvider;

    private Provider<SubscriptionDao> provideSubscriptionDaoProvider;

    private Provider<SubscriptionParser> provideSubscriptionParserProvider;

    private Provider<SubscriptionRepository> subscriptionRepositoryProvider;

    private Provider<XrayConfigGenerator> provideXrayConfigGeneratorProvider;

    private Provider<XrayProcessManager> provideXrayProcessManagerProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.vpnStateManagerProvider = DoubleCheck.provider(new SwitchingProvider<VpnStateManager>(singletonCImpl, 0));
      this.preferencesManagerProvider = DoubleCheck.provider(new SwitchingProvider<PreferencesManager>(singletonCImpl, 1));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 4));
      this.provideServerDaoProvider = DoubleCheck.provider(new SwitchingProvider<ServerDao>(singletonCImpl, 3));
      this.provideGsonProvider = DoubleCheck.provider(new SwitchingProvider<Gson>(singletonCImpl, 6));
      this.provideConfigSerializerProvider = DoubleCheck.provider(new SwitchingProvider<ConfigSerializer>(singletonCImpl, 5));
      this.serverRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ServerRepository>(singletonCImpl, 2));
      this.vpnConnectionManagerProvider = DoubleCheck.provider(new SwitchingProvider<VpnConnectionManager>(singletonCImpl, 7));
      this.provideAppRuleDaoProvider = DoubleCheck.provider(new SwitchingProvider<AppRuleDao>(singletonCImpl, 8));
      this.logBufferProvider = DoubleCheck.provider(new SwitchingProvider<LogBuffer>(singletonCImpl, 9));
      this.provideConfigParserProvider = DoubleCheck.provider(new SwitchingProvider<ConfigParser>(singletonCImpl, 10));
      this.provideSubscriptionDaoProvider = DoubleCheck.provider(new SwitchingProvider<SubscriptionDao>(singletonCImpl, 12));
      this.provideSubscriptionParserProvider = DoubleCheck.provider(new SwitchingProvider<SubscriptionParser>(singletonCImpl, 13));
      this.subscriptionRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<SubscriptionRepository>(singletonCImpl, 11));
      this.provideXrayConfigGeneratorProvider = DoubleCheck.provider(new SwitchingProvider<XrayConfigGenerator>(singletonCImpl, 14));
      this.provideXrayProcessManagerProvider = DoubleCheck.provider(new SwitchingProvider<XrayProcessManager>(singletonCImpl, 15));
    }

    @Override
    public void injectTAMTunnelApp(TAMTunnelApp tAMTunnelApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.tamtunnel.app.vpn.VpnStateManager 
          return (T) new VpnStateManager();

          case 1: // com.tamtunnel.app.utils.PreferencesManager 
          return (T) new PreferencesManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.tamtunnel.app.repository.ServerRepository 
          return (T) new ServerRepository(singletonCImpl.provideServerDaoProvider.get(), singletonCImpl.preferencesManagerProvider.get(), singletonCImpl.provideConfigSerializerProvider.get());

          case 3: // com.tamtunnel.app.database.dao.ServerDao 
          return (T) AppModule_ProvideServerDaoFactory.provideServerDao(singletonCImpl.provideDatabaseProvider.get());

          case 4: // com.tamtunnel.app.database.AppDatabase 
          return (T) AppModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 5: // com.tamtunnel.app.config.ConfigSerializer 
          return (T) AppModule_ProvideConfigSerializerFactory.provideConfigSerializer(singletonCImpl.provideGsonProvider.get());

          case 6: // com.google.gson.Gson 
          return (T) AppModule_ProvideGsonFactory.provideGson();

          case 7: // com.tamtunnel.app.vpn.VpnConnectionManager 
          return (T) new VpnConnectionManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 8: // com.tamtunnel.app.database.dao.AppRuleDao 
          return (T) AppModule_ProvideAppRuleDaoFactory.provideAppRuleDao(singletonCImpl.provideDatabaseProvider.get());

          case 9: // com.tamtunnel.app.utils.LogBuffer 
          return (T) new LogBuffer();

          case 10: // com.tamtunnel.app.config.ConfigParser 
          return (T) AppModule_ProvideConfigParserFactory.provideConfigParser(singletonCImpl.provideGsonProvider.get());

          case 11: // com.tamtunnel.app.repository.SubscriptionRepository 
          return (T) new SubscriptionRepository(singletonCImpl.provideSubscriptionDaoProvider.get(), singletonCImpl.provideServerDaoProvider.get(), singletonCImpl.provideSubscriptionParserProvider.get(), singletonCImpl.provideConfigSerializerProvider.get());

          case 12: // com.tamtunnel.app.database.dao.SubscriptionDao 
          return (T) AppModule_ProvideSubscriptionDaoFactory.provideSubscriptionDao(singletonCImpl.provideDatabaseProvider.get());

          case 13: // com.tamtunnel.app.subscription.SubscriptionParser 
          return (T) AppModule_ProvideSubscriptionParserFactory.provideSubscriptionParser(singletonCImpl.provideConfigParserProvider.get(), singletonCImpl.provideGsonProvider.get());

          case 14: // com.tamtunnel.app.xray.XrayConfigGenerator 
          return (T) AppModule_ProvideXrayConfigGeneratorFactory.provideXrayConfigGenerator(singletonCImpl.provideGsonProvider.get());

          case 15: // com.tamtunnel.app.xray.XrayProcessManager 
          return (T) AppModule_ProvideXrayProcessManagerFactory.provideXrayProcessManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.logBufferProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
