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
public final class ToggleWorkerAvailabilityUseCase_Factory implements Factory<ToggleWorkerAvailabilityUseCase> {
  private final Provider<WorkerRepository> workerRepositoryProvider;

  public ToggleWorkerAvailabilityUseCase_Factory(
      Provider<WorkerRepository> workerRepositoryProvider) {
    this.workerRepositoryProvider = workerRepositoryProvider;
  }

  @Override
  public ToggleWorkerAvailabilityUseCase get() {
    return newInstance(workerRepositoryProvider.get());
  }

  public static ToggleWorkerAvailabilityUseCase_Factory create(
      Provider<WorkerRepository> workerRepositoryProvider) {
    return new ToggleWorkerAvailabilityUseCase_Factory(workerRepositoryProvider);
  }

  public static ToggleWorkerAvailabilityUseCase newInstance(WorkerRepository workerRepository) {
    return new ToggleWorkerAvailabilityUseCase(workerRepository);
  }
}
