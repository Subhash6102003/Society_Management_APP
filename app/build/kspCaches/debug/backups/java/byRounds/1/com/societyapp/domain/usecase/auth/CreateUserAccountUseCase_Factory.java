package com.societyapp.domain.usecase.auth;

import com.societyapp.domain.repository.UserRepository;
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
public final class CreateUserAccountUseCase_Factory implements Factory<CreateUserAccountUseCase> {
  private final Provider<UserRepository> userRepositoryProvider;

  public CreateUserAccountUseCase_Factory(Provider<UserRepository> userRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public CreateUserAccountUseCase get() {
    return newInstance(userRepositoryProvider.get());
  }

  public static CreateUserAccountUseCase_Factory create(
      Provider<UserRepository> userRepositoryProvider) {
    return new CreateUserAccountUseCase_Factory(userRepositoryProvider);
  }

  public static CreateUserAccountUseCase newInstance(UserRepository userRepository) {
    return new CreateUserAccountUseCase(userRepository);
  }
}
