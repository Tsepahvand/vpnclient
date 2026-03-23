package com.tamtunnel.app.repository;

import com.tamtunnel.app.config.ConfigSerializer;
import com.tamtunnel.app.database.dao.ServerDao;
import com.tamtunnel.app.utils.PreferencesManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class ServerRepository_Factory implements Factory<ServerRepository> {
  private final Provider<ServerDao> serverDaoProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  private final Provider<ConfigSerializer> configSerializerProvider;

  public ServerRepository_Factory(Provider<ServerDao> serverDaoProvider,
      Provider<PreferencesManager> preferencesManagerProvider,
      Provider<ConfigSerializer> configSerializerProvider) {
    this.serverDaoProvider = serverDaoProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
    this.configSerializerProvider = configSerializerProvider;
  }

  @Override
  public ServerRepository get() {
    return newInstance(serverDaoProvider.get(), preferencesManagerProvider.get(), configSerializerProvider.get());
  }

  public static ServerRepository_Factory create(Provider<ServerDao> serverDaoProvider,
      Provider<PreferencesManager> preferencesManagerProvider,
      Provider<ConfigSerializer> configSerializerProvider) {
    return new ServerRepository_Factory(serverDaoProvider, preferencesManagerProvider, configSerializerProvider);
  }

  public static ServerRepository newInstance(ServerDao serverDao,
      PreferencesManager preferencesManager, ConfigSerializer configSerializer) {
    return new ServerRepository(serverDao, preferencesManager, configSerializer);
  }
}
