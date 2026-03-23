package com.tamtunnel.app.di;

import com.google.gson.Gson;
import com.tamtunnel.app.config.ConfigParser;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideConfigParserFactory implements Factory<ConfigParser> {
  private final Provider<Gson> gsonProvider;

  public AppModule_ProvideConfigParserFactory(Provider<Gson> gsonProvider) {
    this.gsonProvider = gsonProvider;
  }

  @Override
  public ConfigParser get() {
    return provideConfigParser(gsonProvider.get());
  }

  public static AppModule_ProvideConfigParserFactory create(Provider<Gson> gsonProvider) {
    return new AppModule_ProvideConfigParserFactory(gsonProvider);
  }

  public static ConfigParser provideConfigParser(Gson gson) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideConfigParser(gson));
  }
}
