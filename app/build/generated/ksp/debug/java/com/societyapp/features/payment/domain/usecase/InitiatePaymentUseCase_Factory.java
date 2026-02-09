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
public final class InitiatePaymentUseCase_Factory implements Factory<InitiatePaymentUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public InitiatePaymentUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public InitiatePaymentUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static InitiatePaymentUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new InitiatePaymentUseCase_Factory(paymentRepositoryProvider);
  }

  public static InitiatePaymentUseCase newInstance(PaymentRepository paymentRepository) {
    return new InitiatePaymentUseCase(paymentRepository);
  }
}
