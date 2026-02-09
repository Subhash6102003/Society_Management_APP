package com.societyapp.di;

import com.societyapp.data.database.SocietyDatabase;
import com.societyapp.data.database.dao.AnnouncementDao;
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
public final class DatabaseModule_ProvideAnnouncementDaoFactory implements Factory<AnnouncementDao> {
  private final Provider<SocietyDatabase> databaseProvider;

  public DatabaseModule_ProvideAnnouncementDaoFactory(Provider<SocietyDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public AnnouncementDao get() {
    return provideAnnouncementDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideAnnouncementDaoFactory create(
      Provider<SocietyDatabase> databaseProvider) {
    return new DatabaseModule_ProvideAnnouncementDaoFactory(databaseProvider);
  }

  public static AnnouncementDao provideAnnouncementDao(SocietyDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideAnnouncementDao(database));
  }
}
