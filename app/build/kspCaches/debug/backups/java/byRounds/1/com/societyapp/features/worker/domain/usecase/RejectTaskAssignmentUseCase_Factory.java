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
public final class RejectTaskAssignmentUseCase_Factory implements Factory<RejectTaskAssignmentUseCase> {
  private final Provider<WorkerRepository> workerRepositoryProvider;

  public RejectTaskAssignmentUseCase_Factory(Provider<WorkerRepository> workerRepositoryProvider) {
    this.workerRepositoryProvider = workerRepositoryProvider;
  }

  @Override
  public RejectTaskAssignmentUseCase get() {
    return newInstance(workerRepositoryProvider.get());
  }

  public static RejectTaskAssignmentUseCase_Factory create(
      Provider<WorkerRepository> workerRepositoryProvider) {
    return new RejectTaskAssignmentUseCase_Factory(workerRepositoryProvider);
  }

  public static RejectTaskAssignmentUseCase newInstance(WorkerRepository workerRepository) {
    return new RejectTaskAssignmentUseCase(workerRepository);
  }
}
