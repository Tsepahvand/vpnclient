package com.tamtunnel.app.di;

import com.google.gson.Gson;
import com.tamtunnel.app.config.ConfigSerializer;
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
public final class AppModule_ProvideConfigSerializerFactory implements Factory<ConfigSerializer> {
  private final Provider<Gson> gsonProvider;

  public AppModule_ProvideConfigSerializerFactory(Provider<Gson> gsonProvider) {
    this.gsonProvider = gsonProvider;
  }

  @Override
  public ConfigSerializer get() {
    return provideConfigSerializer(gsonProvider.get());
  }

  public static AppModule_ProvideConfigSerializerFactory create(Provider<Gson> gsonProvider) {
    return new AppModule_ProvideConfigSerializerFactory(gsonProvider);
  }

  public static ConfigSerializer provideConfigSerializer(Gson gson) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideConfigSerializer(gson));
  }
}
