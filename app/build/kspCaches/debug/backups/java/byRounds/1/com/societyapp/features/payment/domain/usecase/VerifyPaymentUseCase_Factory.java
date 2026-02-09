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
public final class VerifyPaymentUseCase_Factory implements Factory<VerifyPaymentUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public VerifyPaymentUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public VerifyPaymentUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static VerifyPaymentUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new VerifyPaymentUseCase_Factory(paymentRepositoryProvider);
  }

  public static VerifyPaymentUseCase newInstance(PaymentRepository paymentRepository) {
    return new VerifyPaymentUseCase(paymentRepository);
  }
}
