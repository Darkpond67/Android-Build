package com.headlinesnow.android.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class WidgetUpdateWorker_AssistedFactory_Impl implements WidgetUpdateWorker_AssistedFactory {
  private final WidgetUpdateWorker_Factory delegateFactory;

  WidgetUpdateWorker_AssistedFactory_Impl(WidgetUpdateWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public WidgetUpdateWorker create(Context arg0, WorkerParameters arg1) {
    return delegateFactory.get(arg0, arg1);
  }

  public static Provider<WidgetUpdateWorker_AssistedFactory> create(
      WidgetUpdateWorker_Factory delegateFactory) {
    return InstanceFactory.create(new WidgetUpdateWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<WidgetUpdateWorker_AssistedFactory> createFactoryProvider(
      WidgetUpdateWorker_Factory delegateFactory) {
    return InstanceFactory.create(new WidgetUpdateWorker_AssistedFactory_Impl(delegateFactory));
  }
}
