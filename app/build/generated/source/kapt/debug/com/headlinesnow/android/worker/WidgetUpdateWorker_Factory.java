package com.headlinesnow.android.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.headlinesnow.android.data.repository.NewsRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class WidgetUpdateWorker_Factory {
  private final Provider<NewsRepository> newsRepositoryProvider;

  public WidgetUpdateWorker_Factory(Provider<NewsRepository> newsRepositoryProvider) {
    this.newsRepositoryProvider = newsRepositoryProvider;
  }

  public WidgetUpdateWorker get(Context appContext, WorkerParameters workerParams) {
    return newInstance(appContext, workerParams, newsRepositoryProvider.get());
  }

  public static WidgetUpdateWorker_Factory create(Provider<NewsRepository> newsRepositoryProvider) {
    return new WidgetUpdateWorker_Factory(newsRepositoryProvider);
  }

  public static WidgetUpdateWorker newInstance(Context appContext, WorkerParameters workerParams,
      NewsRepository newsRepository) {
    return new WidgetUpdateWorker(appContext, workerParams, newsRepository);
  }
}
