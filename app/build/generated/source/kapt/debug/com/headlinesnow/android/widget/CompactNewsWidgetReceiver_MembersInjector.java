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
public final class CompactNewsWidgetReceiver_MembersInjector implements MembersInjector<CompactNewsWidgetReceiver> {
  private final Provider<NewsRepository> newsRepositoryProvider;

  public CompactNewsWidgetReceiver_MembersInjector(
      Provider<NewsRepository> newsRepositoryProvider) {
    this.newsRepositoryProvider = newsRepositoryProvider;
  }

  public static MembersInjector<CompactNewsWidgetReceiver> create(
      Provider<NewsRepository> newsRepositoryProvider) {
    return new CompactNewsWidgetReceiver_MembersInjector(newsRepositoryProvider);
  }

  @Override
  public void injectMembers(CompactNewsWidgetReceiver instance) {
    injectNewsRepository(instance, newsRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.headlinesnow.android.widget.CompactNewsWidgetReceiver.newsRepository")
  public static void injectNewsRepository(CompactNewsWidgetReceiver instance,
      NewsRepository newsRepository) {
    instance.newsRepository = newsRepository;
  }
}
