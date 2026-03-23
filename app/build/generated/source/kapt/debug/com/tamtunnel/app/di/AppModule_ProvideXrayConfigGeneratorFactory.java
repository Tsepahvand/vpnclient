package com.tamtunnel.app.di;

import com.google.gson.Gson;
import com.tamtunnel.app.xray.XrayConfigGenerator;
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
public final class AppModule_ProvideXrayConfigGeneratorFactory implements Factory<XrayConfigGenerator> {
  private final Provider<Gson> gsonProvider;

  public AppModule_ProvideXrayConfigGeneratorFactory(Provider<Gson> gsonProvider) {
    this.gsonProvider = gsonProvider;
  }

  @Override
  public XrayConfigGenerator get() {
    return provideXrayConfigGenerator(gsonProvider.get());
  }

  public static AppModule_ProvideXrayConfigGeneratorFactory create(Provider<Gson> gsonProvider) {
    return new AppModule_ProvideXrayConfigGeneratorFactory(gsonProvider);
  }

  public static XrayConfigGenerator provideXrayConfigGenerator(Gson gson) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideXrayConfigGenerator(gson));
  }
}
