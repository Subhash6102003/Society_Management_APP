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
public final class SignOutUserUseCase_Factory implements Factory<SignOutUserUseCase> {
  private final Provider<UserRepository> userRepositoryProvider;

  public SignOutUserUseCase_Factory(Provider<UserRepository> userRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public SignOutUserUseCase get() {
    return newInstance(userRepositoryProvider.get());
  }

  public static SignOutUserUseCase_Factory create(Provider<UserRepository> userRepositoryProvider) {
    return new SignOutUserUseCase_Factory(userRepositoryProvider);
  }

  public static SignOutUserUseCase newInstance(UserRepository userRepository) {
    return new SignOutUserUseCase(userRepository);
  }
}
