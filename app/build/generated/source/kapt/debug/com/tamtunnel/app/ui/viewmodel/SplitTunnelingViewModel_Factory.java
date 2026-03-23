package com.tamtunnel.app.ui.viewmodel;

import android.content.Context;
import com.tamtunnel.app.database.dao.AppRuleDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class SplitTunnelingViewModel_Factory implements Factory<SplitTunnelingViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<AppRuleDao> appRuleDaoProvider;

  public SplitTunnelingViewModel_Factory(Provider<Context> contextProvider,
      Provider<AppRuleDao> appRuleDaoProvider) {
    this.contextProvider = contextProvider;
    this.appRuleDaoProvider = appRuleDaoProvider;
  }

  @Override
  public SplitTunnelingViewModel get() {
    return newInstance(contextProvider.get(), appRuleDaoProvider.get());
  }

  public static SplitTunnelingViewModel_Factory create(Provider<Context> contextProvider,
      Provider<AppRuleDao> appRuleDaoProvider) {
    return new SplitTunnelingViewModel_Factory(contextProvider, appRuleDaoProvider);
  }

  public static SplitTunnelingViewModel newInstance(Context context, AppRuleDao appRuleDao) {
    return new SplitTunnelingViewModel(context, appRuleDao);
  }
}
