package com.societyapp.features.auth.presentation;

import com.google.firebase.auth.FirebaseAuth;
import com.societyapp.data.repository.UserRepository;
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
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<FirebaseAuth> firebaseAuthProvider;

  public AuthViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<FirebaseAuth> firebaseAuthProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.firebaseAuthProvider = firebaseAuthProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(userRepositoryProvider.get(), firebaseAuthProvider.get());
  }

  public static AuthViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<FirebaseAuth> firebaseAuthProvider) {
    return new AuthViewModel_Factory(userRepositoryProvider, firebaseAuthProvider);
  }

  public static AuthViewModel newInstance(UserRepository userRepository,
      FirebaseAuth firebaseAuth) {
    return new AuthViewModel(userRepository, firebaseAuth);
  }
}
