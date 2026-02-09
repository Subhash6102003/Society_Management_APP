package com.societyapp.di;

import com.societyapp.data.database.SocietyDatabase;
import com.societyapp.data.database.dao.PaymentDao;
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
public final class DatabaseModule_ProvidePaymentDaoFactory implements Factory<PaymentDao> {
  private final Provider<SocietyDatabase> databaseProvider;

  public DatabaseModule_ProvidePaymentDaoFactory(Provider<SocietyDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public PaymentDao get() {
    return providePaymentDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvidePaymentDaoFactory create(
      Provider<SocietyDatabase> databaseProvider) {
    return new DatabaseModule_ProvidePaymentDaoFactory(databaseProvider);
  }

  public static PaymentDao providePaymentDao(SocietyDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.providePaymentDao(database));
  }
}
