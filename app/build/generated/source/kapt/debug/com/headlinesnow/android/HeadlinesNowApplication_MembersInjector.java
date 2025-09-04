package com.headlinesnow.android;

import androidx.hilt.work.HiltWorkerFactory;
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
    "KotlinInternalInJava",
    "cast"
})
public final class HeadlinesNowApplication_MembersInjector implements MembersInjector<HeadlinesNowApplication> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public HeadlinesNowApplication_MembersInjector(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<HeadlinesNowApplication> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new HeadlinesNowApplication_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(HeadlinesNowApplication instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.headlinesnow.android.HeadlinesNowApplication.workerFactory")
  public static void injectWorkerFactory(HeadlinesNowApplication instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
