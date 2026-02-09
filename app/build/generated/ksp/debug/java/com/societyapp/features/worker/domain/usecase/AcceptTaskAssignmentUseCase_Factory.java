package com.societyapp.features.worker.domain.usecase;

import com.societyapp.features.worker.domain.repository.WorkerRepository;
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
public final class AcceptTaskAssignmentUseCase_Factory implements Factory<AcceptTaskAssignmentUseCase> {
  private final Provider<WorkerRepository> workerRepositoryProvider;

  public AcceptTaskAssignmentUseCase_Factory(Provider<WorkerRepository> workerRepositoryProvider) {
    this.workerRepositoryProvider = workerRepositoryProvider;
  }

  @Override
  public AcceptTaskAssignmentUseCase get() {
    return newInstance(workerRepositoryProvider.get());
  }

  public static AcceptTaskAssignmentUseCase_Factory create(
      Provider<WorkerRepository> workerRepositoryProvider) {
    return new AcceptTaskAssignmentUseCase_Factory(workerRepositoryProvider);
  }

  public static AcceptTaskAssignmentUseCase newInstance(WorkerRepository workerRepository) {
    return new AcceptTaskAssignmentUseCase(workerRepository);
  }
}
