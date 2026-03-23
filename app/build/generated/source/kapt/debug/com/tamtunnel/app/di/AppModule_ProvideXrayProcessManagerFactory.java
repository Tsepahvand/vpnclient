package com.tamtunnel.app.di;

import android.content.Context;
import com.tamtunnel.app.utils.LogBuffer;
import com.tamtunnel.app.xray.XrayProcessManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppModule_ProvideXrayProcessManagerFactory implements Factory<XrayProcessManager> {
  private final Provider<Context> contextProvider;

  private final Provider<LogBuffer> logBufferProvider;

  public AppModule_ProvideXrayProcessManagerFactory(Provider<Context> contextProvider,
      Provider<LogBuffer> logBufferProvider) {
    this.contextProvider = contextProvider;
    this.logBufferProvider = logBufferProvider;
  }

  @Override
  public XrayProcessManager get() {
    return provideXrayProcessManager(contextProvider.get(), logBufferProvider.get());
  }

  public static AppModule_ProvideXrayProcessManagerFactory create(Provider<Context> contextProvider,
      Provider<LogBuffer> logBufferProvider) {
    return new AppModule_ProvideXrayProcessManagerFactory(contextProvider, logBufferProvider);
  }

  public static XrayProcessManager provideXrayProcessManager(Context context, LogBuffer logBuffer) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideXrayProcessManager(context, logBuffer));
  }
}
