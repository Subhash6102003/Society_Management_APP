package com.societyapp.features.worker.presentation;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class WorkerViewModel_Factory implements Factory<WorkerViewModel> {
  @Override
  public WorkerViewModel get() {
    return newInstance();
  }

  public static WorkerViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static WorkerViewModel newInstance() {
    return new WorkerViewModel();
  }

  private static final class InstanceHolder {
    private static final WorkerViewModel_Factory INSTANCE = new WorkerViewModel_Factory();
  }
}
