package com.tamtunnel.app.ui.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.tamtunnel.app.config.ConfigParser;
import com.tamtunnel.app.config.ConfigSerializer;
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
public final class ServerEditViewModel_Factory implements Factory<ServerEditViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<ServerRepository> serverRepositoryProvider;

  private final Provider<ConfigParser> configParserProvider;

  private final Provider<ConfigSerializer> configSerializerProvider;

  public ServerEditViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ServerRepository> serverRepositoryProvider,
      Provider<ConfigParser> configParserProvider,
      Provider<ConfigSerializer> configSerializerProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.serverRepositoryProvider = serverRepositoryProvider;
    this.configParserProvider = configParserProvider;
    this.configSerializerProvider = configSerializerProvider;
  }

  @Override
  public ServerEditViewModel get() {
    return newInstance(savedStateHandleProvider.get(), serverRepositoryProvider.get(), configParserProvider.get(), configSerializerProvider.get());
  }

  public static ServerEditViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ServerRepository> serverRepositoryProvider,
      Provider<ConfigParser> configParserProvider,
      Provider<ConfigSerializer> configSerializerProvider) {
    return new ServerEditViewModel_Factory(savedStateHandleProvider, serverRepositoryProvider, configParserProvider, configSerializerProvider);
  }

  public static ServerEditViewModel newInstance(SavedStateHandle savedStateHandle,
      ServerRepository serverRepository, ConfigParser configParser,
      ConfigSerializer configSerializer) {
    return new ServerEditViewModel(savedStateHandle, serverRepository, configParser, configSerializer);
  }
}
