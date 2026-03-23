package com.tamtunnel.app.di;

import com.google.gson.Gson;
import com.tamtunnel.app.config.ConfigParser;
import com.tamtunnel.app.subscription.SubscriptionParser;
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
public final class AppModule_ProvideSubscriptionParserFactory implements Factory<SubscriptionParser> {
  private final Provider<ConfigParser> configParserProvider;

  private final Provider<Gson> gsonProvider;

  public AppModule_ProvideSubscriptionParserFactory(Provider<ConfigParser> configParserProvider,
      Provider<Gson> gsonProvider) {
    this.configParserProvider = configParserProvider;
    this.gsonProvider = gsonProvider;
  }

  @Override
  public SubscriptionParser get() {
    return provideSubscriptionParser(configParserProvider.get(), gsonProvider.get());
  }

  public static AppModule_ProvideSubscriptionParserFactory create(
      Provider<ConfigParser> configParserProvider, Provider<Gson> gsonProvider) {
    return new AppModule_ProvideSubscriptionParserFactory(configParserProvider, gsonProvider);
  }

  public static SubscriptionParser provideSubscriptionParser(ConfigParser configParser, Gson gson) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSubscriptionParser(configParser, gson));
  }
}
