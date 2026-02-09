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
public final class UpdateWorkerAvailabilityUseCase_Factory implements Factory<UpdateWorkerAvailabilityUseCase> {
  private final Provider<WorkerRepository> workerRepositoryProvider;

  public UpdateWorkerAvailabilityUseCase_Factory(
      Provider<WorkerRepository> workerRepositoryProvider) {
    this.workerRepositoryProvider = workerRepositoryProvider;
  }

  @Override
  public UpdateWorkerAvailabilityUseCase get() {
    return newInstance(workerRepositoryProvider.get());
  }

  public static UpdateWorkerAvailabilityUseCase_Factory create(
      Provider<WorkerRepository> workerRepositoryProvider) {
    return new UpdateWorkerAvailabilityUseCase_Factory(workerRepositoryProvider);
  }

  public static UpdateWorkerAvailabilityUseCase newInstance(WorkerRepository workerRepository) {
    return new UpdateWorkerAvailabilityUseCase(workerRepository);
  }
}
