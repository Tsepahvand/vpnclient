package com.tamtunnel.app.utils;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class LogBuffer_Factory implements Factory<LogBuffer> {
  @Override
  public LogBuffer get() {
    return newInstance();
  }

  public static LogBuffer_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static LogBuffer newInstance() {
    return new LogBuffer();
  }

  private static final class InstanceHolder {
    private static final LogBuffer_Factory INSTANCE = new LogBuffer_Factory();
  }
}
