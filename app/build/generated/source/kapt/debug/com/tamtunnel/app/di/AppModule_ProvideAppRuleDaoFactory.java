package com.tamtunnel.app.di;

import com.tamtunnel.app.database.AppDatabase;
import com.tamtunnel.app.database.dao.AppRuleDao;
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
public final class AppModule_ProvideAppRuleDaoFactory implements Factory<AppRuleDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideAppRuleDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public AppRuleDao get() {
    return provideAppRuleDao(dbProvider.get());
  }

  public static AppModule_ProvideAppRuleDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideAppRuleDaoFactory(dbProvider);
  }

  public static AppRuleDao provideAppRuleDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideAppRuleDao(db));
  }
}
