package com.societyapp.domain.usecase.visitor;

import com.societyapp.domain.repository.VisitorRepository;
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
public final class CreateVisitorEntryUseCase_Factory implements Factory<CreateVisitorEntryUseCase> {
  private final Provider<VisitorRepository> visitorRepositoryProvider;

  public CreateVisitorEntryUseCase_Factory(Provider<VisitorRepository> visitorRepositoryProvider) {
    this.visitorRepositoryProvider = visitorRepositoryProvider;
  }

  @Override
  public CreateVisitorEntryUseCase get() {
    return newInstance(visitorRepositoryProvider.get());
  }

  public static CreateVisitorEntryUseCase_Factory create(
      Provider<VisitorRepository> visitorRepositoryProvider) {
    return new CreateVisitorEntryUseCase_Factory(visitorRepositoryProvider);
  }

  public static CreateVisitorEntryUseCase newInstance(VisitorRepository visitorRepository) {
    return new CreateVisitorEntryUseCase(visitorRepository);
  }
}
