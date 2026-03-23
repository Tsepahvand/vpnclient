package com.tamtunnel.app.ui.viewmodel;

import com.tamtunnel.app.utils.LogBuffer;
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
public final class LogsViewModel_Factory implements Factory<LogsViewModel> {
  private final Provider<LogBuffer> logBufferProvider;

  public LogsViewModel_Factory(Provider<LogBuffer> logBufferProvider) {
    this.logBufferProvider = logBufferProvider;
  }

  @Override
  public LogsViewModel get() {
    return newInstance(logBufferProvider.get());
  }

  public static LogsViewModel_Factory create(Provider<LogBuffer> logBufferProvider) {
    return new LogsViewModel_Factory(logBufferProvider);
  }

  public static LogsViewModel newInstance(LogBuffer logBuffer) {
    return new LogsViewModel(logBuffer);
  }
}
