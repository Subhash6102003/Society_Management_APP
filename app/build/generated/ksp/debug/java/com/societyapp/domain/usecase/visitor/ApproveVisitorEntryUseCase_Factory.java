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
public final class ApproveVisitorEntryUseCase_Factory implements Factory<ApproveVisitorEntryUseCase> {
  private final Provider<VisitorRepository> visitorRepositoryProvider;

  public ApproveVisitorEntryUseCase_Factory(Provider<VisitorRepository> visitorRepositoryProvider) {
    this.visitorRepositoryProvider = visitorRepositoryProvider;
  }

  @Override
  public ApproveVisitorEntryUseCase get() {
    return newInstance(visitorRepositoryProvider.get());
  }

  public static ApproveVisitorEntryUseCase_Factory create(
      Provider<VisitorRepository> visitorRepositoryProvider) {
    return new ApproveVisitorEntryUseCase_Factory(visitorRepositoryProvider);
  }

  public static ApproveVisitorEntryUseCase newInstance(VisitorRepository visitorRepository) {
    return new ApproveVisitorEntryUseCase(visitorRepository);
  }
}
