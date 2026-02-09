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
public final class CancelPaymentUseCase_Factory implements Factory<CancelPaymentUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public CancelPaymentUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public CancelPaymentUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static CancelPaymentUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new CancelPaymentUseCase_Factory(paymentRepositoryProvider);
  }

  public static CancelPaymentUseCase newInstance(PaymentRepository paymentRepository) {
    return new CancelPaymentUseCase(paymentRepository);
  }
}
