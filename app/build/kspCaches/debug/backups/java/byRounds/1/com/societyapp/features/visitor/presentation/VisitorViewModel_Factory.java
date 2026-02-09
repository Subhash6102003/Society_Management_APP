package com.societyapp.features.visitor.presentation;

import com.societyapp.data.repository.UserRepository;
import com.societyapp.data.repository.VisitorRepository;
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
    "cast",
    "deprecation"
})
public final class VisitorViewModel_Factory implements Factory<VisitorViewModel> {
  private final Provider<VisitorRepository> visitorRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public VisitorViewModel_Factory(Provider<VisitorRepository> visitorRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.visitorRepositoryProvider = visitorRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public VisitorViewModel get() {
    return newInstance(visitorRepositoryProvider.get(), userRepositoryProvider.get());
  }

  public static VisitorViewModel_Factory create(
      Provider<VisitorRepository> visitorRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new VisitorViewModel_Factory(visitorRepositoryProvider, userRepositoryProvider);
  }

  public static VisitorViewModel newInstance(VisitorRepository visitorRepository,
      UserRepository userRepository) {
    return new VisitorViewModel(visitorRepository, userRepository);
  }
}
