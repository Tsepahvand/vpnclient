package com.tamtunnel.app.ui;

import com.tamtunnel.app.vpn.VpnStateManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<VpnStateManager> vpnStateManagerProvider;

  public MainActivity_MembersInjector(Provider<VpnStateManager> vpnStateManagerProvider) {
    this.vpnStateManagerProvider = vpnStateManagerProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<VpnStateManager> vpnStateManagerProvider) {
    return new MainActivity_MembersInjector(vpnStateManagerProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectVpnStateManager(instance, vpnStateManagerProvider.get());
  }

  @InjectedFieldSignature("com.tamtunnel.app.ui.MainActivity.vpnStateManager")
  public static void injectVpnStateManager(MainActivity instance, VpnStateManager vpnStateManager) {
    instance.vpnStateManager = vpnStateManager;
  }
}
