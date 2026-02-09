package com.societyapp.data.repository;

import com.societyapp.data.database.dao.VisitorDao;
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
public final class VisitorRepository_Factory implements Factory<VisitorRepository> {
  private final Provider<VisitorDao> visitorDaoProvider;

  public VisitorRepository_Factory(Provider<VisitorDao> visitorDaoProvider) {
    this.visitorDaoProvider = visitorDaoProvider;
  }

  @Override
  public VisitorRepository get() {
    return newInstance(visitorDaoProvider.get());
  }

  public static VisitorRepository_Factory create(Provider<VisitorDao> visitorDaoProvider) {
    return new VisitorRepository_Factory(visitorDaoProvider);
  }

  public static VisitorRepository newInstance(VisitorDao visitorDao) {
    return new VisitorRepository(visitorDao);
  }
}
