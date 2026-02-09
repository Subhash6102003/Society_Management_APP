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
public final class UpdatePaymentUseCase_Factory implements Factory<UpdatePaymentUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public UpdatePaymentUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public UpdatePaymentUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static UpdatePaymentUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new UpdatePaymentUseCase_Factory(paymentRepositoryProvider);
  }

  public static UpdatePaymentUseCase newInstance(PaymentRepository paymentRepository) {
    return new UpdatePaymentUseCase(paymentRepository);
  }
}
