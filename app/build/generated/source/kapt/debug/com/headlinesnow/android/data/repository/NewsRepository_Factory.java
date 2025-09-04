package com.headlinesnow.android.data.repository;

import com.headlinesnow.android.data.api.NewsApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class NewsRepository_Factory implements Factory<NewsRepository> {
  private final Provider<NewsApiService> newsApiServiceProvider;

  public NewsRepository_Factory(Provider<NewsApiService> newsApiServiceProvider) {
    this.newsApiServiceProvider = newsApiServiceProvider;
  }

  @Override
  public NewsRepository get() {
    return newInstance(newsApiServiceProvider.get());
  }

  public static NewsRepository_Factory create(Provider<NewsApiService> newsApiServiceProvider) {
    return new NewsRepository_Factory(newsApiServiceProvider);
  }

  public static NewsRepository newInstance(NewsApiService newsApiService) {
    return new NewsRepository(newsApiService);
  }
}
