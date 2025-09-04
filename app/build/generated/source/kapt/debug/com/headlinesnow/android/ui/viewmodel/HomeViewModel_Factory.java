package com.headlinesnow.android.ui.viewmodel;

import com.headlinesnow.android.data.repository.NewsRepository;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<NewsRepository> newsRepositoryProvider;

  public HomeViewModel_Factory(Provider<NewsRepository> newsRepositoryProvider) {
    this.newsRepositoryProvider = newsRepositoryProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(newsRepositoryProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<NewsRepository> newsRepositoryProvider) {
    return new HomeViewModel_Factory(newsRepositoryProvider);
  }

  public static HomeViewModel newInstance(NewsRepository newsRepository) {
    return new HomeViewModel(newsRepository);
  }
}
