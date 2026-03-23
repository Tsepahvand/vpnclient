package com.tamtunnel.app.ui.viewmodel;

import com.tamtunnel.app.utils.PreferencesManager;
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
public final class AppViewModel_Factory implements Factory<AppViewModel> {
  private final Provider<PreferencesManager> preferencesManagerProvider;

  public AppViewModel_Factory(Provider<PreferencesManager> preferencesManagerProvider) {
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public AppViewModel get() {
    return newInstance(preferencesManagerProvider.get());
  }

  public static AppViewModel_Factory create(
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new AppViewModel_Factory(preferencesManagerProvider);
  }

  public static AppViewModel newInstance(PreferencesManager preferencesManager) {
    return new AppViewModel(preferencesManager);
  }
}
