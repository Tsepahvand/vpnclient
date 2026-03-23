package com.tamtunnel.app.vpn;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class VpnConnectionManager_Factory implements Factory<VpnConnectionManager> {
  private final Provider<Context> contextProvider;

  public VpnConnectionManager_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public VpnConnectionManager get() {
    return newInstance(contextProvider.get());
  }

  public static VpnConnectionManager_Factory create(Provider<Context> contextProvider) {
    return new VpnConnectionManager_Factory(contextProvider);
  }

  public static VpnConnectionManager newInstance(Context context) {
    return new VpnConnectionManager(context);
  }
}
