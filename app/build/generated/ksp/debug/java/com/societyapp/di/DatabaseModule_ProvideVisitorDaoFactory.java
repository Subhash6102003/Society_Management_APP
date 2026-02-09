package com.societyapp.di;

import com.societyapp.data.database.SocietyDatabase;
import com.societyapp.data.database.dao.VisitorDao;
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
public final class DatabaseModule_ProvideVisitorDaoFactory implements Factory<VisitorDao> {
  private final Provider<SocietyDatabase> databaseProvider;

  public DatabaseModule_ProvideVisitorDaoFactory(Provider<SocietyDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public VisitorDao get() {
    return provideVisitorDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideVisitorDaoFactory create(
      Provider<SocietyDatabase> databaseProvider) {
    return new DatabaseModule_ProvideVisitorDaoFactory(databaseProvider);
  }

  public static VisitorDao provideVisitorDao(SocietyDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideVisitorDao(database));
  }
}
