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
public final class ValidatePaymentGatewayResponseUseCase_Factory implements Factory<ValidatePaymentGatewayResponseUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public ValidatePaymentGatewayResponseUseCase_Factory(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public ValidatePaymentGatewayResponseUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static ValidatePaymentGatewayResponseUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new ValidatePaymentGatewayResponseUseCase_Factory(paymentRepositoryProvider);
  }

  public static ValidatePaymentGatewayResponseUseCase newInstance(
      PaymentRepository paymentRepository) {
    return new ValidatePaymentGatewayResponseUseCase(paymentRepository);
  }
}
