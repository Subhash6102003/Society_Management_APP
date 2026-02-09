package com.societyapp.data.repository;

import com.societyapp.data.database.dao.WorkerDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class WorkerRepository_Factory implements Factory<WorkerRepository> {
  private final Provider<WorkerDao> workerDaoProvider;

  public WorkerRepository_Factory(Provider<WorkerDao> workerDaoProvider) {
    this.workerDaoProvider = workerDaoProvider;
  }

  @Override
  public WorkerRepository get() {
    return newInstance(workerDaoProvider.get());
  }

  public static WorkerRepository_Factory create(Provider<WorkerDao> workerDaoProvider) {
    return new WorkerRepository_Factory(workerDaoProvider);
  }

  public static WorkerRepository newInstance(WorkerDao workerDao) {
    return new WorkerRepository(workerDao);
  }
}
