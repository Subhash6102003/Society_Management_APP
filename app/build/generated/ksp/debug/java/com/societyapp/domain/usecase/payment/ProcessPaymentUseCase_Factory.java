package com.societyapp.domain.usecase.payment;

import com.societyapp.domain.repository.PaymentRepository;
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
public final class ProcessPaymentUseCase_Factory implements Factory<ProcessPaymentUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public ProcessPaymentUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public ProcessPaymentUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static ProcessPaymentUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new ProcessPaymentUseCase_Factory(paymentRepositoryProvider);
  }

  public static ProcessPaymentUseCase newInstance(PaymentRepository paymentRepository) {
    return new ProcessPaymentUseCase(paymentRepository);
  }
}
