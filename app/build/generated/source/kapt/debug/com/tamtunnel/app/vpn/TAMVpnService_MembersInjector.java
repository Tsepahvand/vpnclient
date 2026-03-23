package com.tamtunnel.app.vpn;

import com.tamtunnel.app.config.ConfigSerializer;
import com.tamtunnel.app.utils.LogBuffer;
import com.tamtunnel.app.utils.PreferencesManager;
import com.tamtunnel.app.xray.XrayConfigGenerator;
import com.tamtunnel.app.xray.XrayProcessManager;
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
public final class TAMVpnService_MembersInjector implements MembersInjector<TAMVpnService> {
  private final Provider<XrayConfigGenerator> xrayConfigGeneratorProvider;

  private final Provider<XrayProcessManager> xrayProcessManagerProvider;

  private final Provider<ConfigSerializer> configSerializerProvider;

  private final Provider<LogBuffer> logBufferProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  public TAMVpnService_MembersInjector(Provider<XrayConfigGenerator> xrayConfigGeneratorProvider,
      Provider<XrayProcessManager> xrayProcessManagerProvider,
      Provider<ConfigSerializer> configSerializerProvider, Provider<LogBuffer> logBufferProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    this.xrayConfigGeneratorProvider = xrayConfigGeneratorProvider;
    this.xrayProcessManagerProvider = xrayProcessManagerProvider;
    this.configSerializerProvider = configSerializerProvider;
    this.logBufferProvider = logBufferProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  public static MembersInjector<TAMVpnService> create(
      Provider<XrayConfigGenerator> xrayConfigGeneratorProvider,
      Provider<XrayProcessManager> xrayProcessManagerProvider,
      Provider<ConfigSerializer> configSerializerProvider, Provider<LogBuffer> logBufferProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new TAMVpnService_MembersInjector(xrayConfigGeneratorProvider, xrayProcessManagerProvider, configSerializerProvider, logBufferProvider, preferencesManagerProvider);
  }

  @Override
  public void injectMembers(TAMVpnService instance) {
    injectXrayConfigGenerator(instance, xrayConfigGeneratorProvider.get());
    injectXrayProcessManager(instance, xrayProcessManagerProvider.get());
    injectConfigSerializer(instance, configSerializerProvider.get());
    injectLogBuffer(instance, logBufferProvider.get());
    injectPreferencesManager(instance, preferencesManagerProvider.get());
  }

  @InjectedFieldSignature("com.tamtunnel.app.vpn.TAMVpnService.xrayConfigGenerator")
  public static void injectXrayConfigGenerator(TAMVpnService instance,
      XrayConfigGenerator xrayConfigGenerator) {
    instance.xrayConfigGenerator = xrayConfigGenerator;
  }

  @InjectedFieldSignature("com.tamtunnel.app.vpn.TAMVpnService.xrayProcessManager")
  public static void injectXrayProcessManager(TAMVpnService instance,
      XrayProcessManager xrayProcessManager) {
    instance.xrayProcessManager = xrayProcessManager;
  }

  @InjectedFieldSignature("com.tamtunnel.app.vpn.TAMVpnService.configSerializer")
  public static void injectConfigSerializer(TAMVpnService instance,
      ConfigSerializer configSerializer) {
    instance.configSerializer = configSerializer;
  }

  @InjectedFieldSignature("com.tamtunnel.app.vpn.TAMVpnService.logBuffer")
  public static void injectLogBuffer(TAMVpnService instance, LogBuffer logBuffer) {
    instance.logBuffer = logBuffer;
  }

  @InjectedFieldSignature("com.tamtunnel.app.vpn.TAMVpnService.preferencesManager")
  public static void injectPreferencesManager(TAMVpnService instance,
      PreferencesManager preferencesManager) {
    instance.preferencesManager = preferencesManager;
  }
}
