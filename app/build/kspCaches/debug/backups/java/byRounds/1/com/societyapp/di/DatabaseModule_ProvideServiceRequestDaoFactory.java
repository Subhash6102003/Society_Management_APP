package com.societyapp.di;

import com.societyapp.data.database.SocietyDatabase;
import com.societyapp.data.database.dao.ServiceRequestDao;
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
public final class DatabaseModule_ProvideServiceRequestDaoFactory implements Factory<ServiceRequestDao> {
  private final Provider<SocietyDatabase> databaseProvider;

  public DatabaseModule_ProvideServiceRequestDaoFactory(
      Provider<SocietyDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public ServiceRequestDao get() {
    return provideServiceRequestDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideServiceRequestDaoFactory create(
      Provider<SocietyDatabase> databaseProvider) {
    return new DatabaseModule_ProvideServiceRequestDaoFactory(databaseProvider);
  }

  public static ServiceRequestDao provideServiceRequestDao(SocietyDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideServiceRequestDao(database));
  }
}
