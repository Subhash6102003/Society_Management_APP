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
public final class DisableAutoPayUseCase_Factory implements Factory<DisableAutoPayUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public DisableAutoPayUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public DisableAutoPayUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static DisableAutoPayUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new DisableAutoPayUseCase_Factory(paymentRepositoryProvider);
  }

  public static DisableAutoPayUseCase newInstance(PaymentRepository paymentRepository) {
    return new DisableAutoPayUseCase(paymentRepository);
  }
}
