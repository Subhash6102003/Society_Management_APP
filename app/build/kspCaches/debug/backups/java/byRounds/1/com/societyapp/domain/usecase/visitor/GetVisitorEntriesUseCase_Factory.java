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
public final class GetVisitorEntriesUseCase_Factory implements Factory<GetVisitorEntriesUseCase> {
  private final Provider<VisitorRepository> visitorRepositoryProvider;

  public GetVisitorEntriesUseCase_Factory(Provider<VisitorRepository> visitorRepositoryProvider) {
    this.visitorRepositoryProvider = visitorRepositoryProvider;
  }

  @Override
  public GetVisitorEntriesUseCase get() {
    return newInstance(visitorRepositoryProvider.get());
  }

  public static GetVisitorEntriesUseCase_Factory create(
      Provider<VisitorRepository> visitorRepositoryProvider) {
    return new GetVisitorEntriesUseCase_Factory(visitorRepositoryProvider);
  }

  public static GetVisitorEntriesUseCase newInstance(VisitorRepository visitorRepository) {
    return new GetVisitorEntriesUseCase(visitorRepository);
  }
}
