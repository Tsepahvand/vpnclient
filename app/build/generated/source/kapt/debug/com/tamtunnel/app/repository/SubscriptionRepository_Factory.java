package com.tamtunnel.app.repository;

import com.tamtunnel.app.config.ConfigSerializer;
import com.tamtunnel.app.database.dao.ServerDao;
import com.tamtunnel.app.database.dao.SubscriptionDao;
import com.tamtunnel.app.subscription.SubscriptionParser;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class SubscriptionRepository_Factory implements Factory<SubscriptionRepository> {
  private final Provider<SubscriptionDao> subscriptionDaoProvider;

  private final Provider<ServerDao> serverDaoProvider;

  private final Provider<SubscriptionParser> subscriptionParserProvider;

  private final Provider<ConfigSerializer> configSerializerProvider;

  public SubscriptionRepository_Factory(Provider<SubscriptionDao> subscriptionDaoProvider,
      Provider<ServerDao> serverDaoProvider,
      Provider<SubscriptionParser> subscriptionParserProvider,
      Provider<ConfigSerializer> configSerializerProvider) {
    this.subscriptionDaoProvider = subscriptionDaoProvider;
    this.serverDaoProvider = serverDaoProvider;
    this.subscriptionParserProvider = subscriptionParserProvider;
    this.configSerializerProvider = configSerializerProvider;
  }

  @Override
  public SubscriptionRepository get() {
    return newInstance(subscriptionDaoProvider.get(), serverDaoProvider.get(), subscriptionParserProvider.get(), configSerializerProvider.get());
  }

  public static SubscriptionRepository_Factory create(
      Provider<SubscriptionDao> subscriptionDaoProvider, Provider<ServerDao> serverDaoProvider,
      Provider<SubscriptionParser> subscriptionParserProvider,
      Provider<ConfigSerializer> configSerializerProvider) {
    return new SubscriptionRepository_Factory(subscriptionDaoProvider, serverDaoProvider, subscriptionParserProvider, configSerializerProvider);
  }

  public static SubscriptionRepository newInstance(SubscriptionDao subscriptionDao,
      ServerDao serverDao, SubscriptionParser subscriptionParser,
      ConfigSerializer configSerializer) {
    return new SubscriptionRepository(subscriptionDao, serverDao, subscriptionParser, configSerializer);
  }
}
