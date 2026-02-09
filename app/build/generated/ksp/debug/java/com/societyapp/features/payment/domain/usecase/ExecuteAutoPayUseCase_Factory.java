package com.societyapp.features.payment.domain.usecase;

import com.societyapp.features.payment.domain.repository.PaymentRepository;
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
public final class ExecuteAutoPayUseCase_Factory implements Factory<ExecuteAutoPayUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public ExecuteAutoPayUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public ExecuteAutoPayUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static ExecuteAutoPayUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new ExecuteAutoPayUseCase_Factory(paymentRepositoryProvider);
  }

  public static ExecuteAutoPayUseCase newInstance(PaymentRepository paymentRepository) {
    return new ExecuteAutoPayUseCase(paymentRepository);
  }
}
