package com.headlinesnow.android.widget;

import android.content.Context;
import com.headlinesnow.android.data.repository.NewsRepository;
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
    "KotlinInternalInJava",
    "cast"
})
public final class RefreshWidgetAction_Factory implements Factory<RefreshWidgetAction> {
  private final Provider<Context> contextProvider;

  private final Provider<NewsRepository> newsRepositoryProvider;

  public RefreshWidgetAction_Factory(Provider<Context> contextProvider,
      Provider<NewsRepository> newsRepositoryProvider) {
    this.contextProvider = contextProvider;
    this.newsRepositoryProvider = newsRepositoryProvider;
  }

  @Override
  public RefreshWidgetAction get() {
    return newInstance(contextProvider.get(), newsRepositoryProvider.get());
  }

  public static RefreshWidgetAction_Factory create(Provider<Context> contextProvider,
      Provider<NewsRepository> newsRepositoryProvider) {
    return new RefreshWidgetAction_Factory(contextProvider, newsRepositoryProvider);
  }

  public static RefreshWidgetAction newInstance(Context context, NewsRepository newsRepository) {
    return new RefreshWidgetAction(context, newsRepository);
  }
}
