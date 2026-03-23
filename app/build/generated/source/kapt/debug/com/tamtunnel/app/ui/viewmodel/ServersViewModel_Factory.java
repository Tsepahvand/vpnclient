package com.tamtunnel.app.ui.viewmodel;

import com.tamtunnel.app.config.ConfigParser;
import com.tamtunnel.app.repository.ServerRepository;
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
public final class ServersViewModel_Factory implements Factory<ServersViewModel> {
  private final Provider<ServerRepository> serverRepositoryProvider;

  private final Provider<ConfigParser> configParserProvider;

  public ServersViewModel_Factory(Provider<ServerRepository> serverRepositoryProvider,
      Provider<ConfigParser> configParserProvider) {
    this.serverRepositoryProvider = serverRepositoryProvider;
    this.configParserProvider = configParserProvider;
  }

  @Override
  public ServersViewModel get() {
    return newInstance(serverRepositoryProvider.get(), configParserProvider.get());
  }

  public static ServersViewModel_Factory create(Provider<ServerRepository> serverRepositoryProvider,
      Provider<ConfigParser> configParserProvider) {
    return new ServersViewModel_Factory(serverRepositoryProvider, configParserProvider);
  }

  public static ServersViewModel newInstance(ServerRepository serverRepository,
      ConfigParser configParser) {
    return new ServersViewModel(serverRepository, configParser);
  }
}
