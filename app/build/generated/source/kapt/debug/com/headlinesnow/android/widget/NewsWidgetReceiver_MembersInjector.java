package com.headlinesnow.android.widget;

import com.headlinesnow.android.data.repository.NewsRepository;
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
public final class NewsWidgetReceiver_MembersInjector implements MembersInjector<NewsWidgetReceiver> {
  private final Provider<NewsRepository> newsRepositoryProvider;

  public NewsWidgetReceiver_MembersInjector(Provider<NewsRepository> newsRepositoryProvider) {
    this.newsRepositoryProvider = newsRepositoryProvider;
  }

  public static MembersInjector<NewsWidgetReceiver> create(
      Provider<NewsRepository> newsRepositoryProvider) {
    return new NewsWidgetReceiver_MembersInjector(newsRepositoryProvider);
  }

  @Override
  public void injectMembers(NewsWidgetReceiver instance) {
    injectNewsRepository(instance, newsRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.headlinesnow.android.widget.NewsWidgetReceiver.newsRepository")
  public static void injectNewsRepository(NewsWidgetReceiver instance,
      NewsRepository newsRepository) {
    instance.newsRepository = newsRepository;
  }
}
