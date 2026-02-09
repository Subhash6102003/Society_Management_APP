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
public final class GetWorkerEarningsUseCase_Factory implements Factory<GetWorkerEarningsUseCase> {
  private final Provider<WorkerRepository> workerRepositoryProvider;

  public GetWorkerEarningsUseCase_Factory(Provider<WorkerRepository> workerRepositoryProvider) {
    this.workerRepositoryProvider = workerRepositoryProvider;
  }

  @Override
  public GetWorkerEarningsUseCase get() {
    return newInstance(workerRepositoryProvider.get());
  }

  public static GetWorkerEarningsUseCase_Factory create(
      Provider<WorkerRepository> workerRepositoryProvider) {
    return new GetWorkerEarningsUseCase_Factory(workerRepositoryProvider);
  }

  public static GetWorkerEarningsUseCase newInstance(WorkerRepository workerRepository) {
    return new GetWorkerEarningsUseCase(workerRepository);
  }
}
