package com.societyapp.di;

import com.societyapp.data.database.SocietyDatabase;
import com.societyapp.data.database.dao.WorkerDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideWorkerDaoFactory implements Factory<WorkerDao> {
  private final Provider<SocietyDatabase> databaseProvider;

  public DatabaseModule_ProvideWorkerDaoFactory(Provider<SocietyDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public WorkerDao get() {
    return provideWorkerDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideWorkerDaoFactory create(
      Provider<SocietyDatabase> databaseProvider) {
    return new DatabaseModule_ProvideWorkerDaoFactory(databaseProvider);
  }

  public static WorkerDao provideWorkerDao(SocietyDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideWorkerDao(database));
  }
}
