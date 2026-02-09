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
public final class UpdatePaymentStatusUseCase_Factory implements Factory<UpdatePaymentStatusUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public UpdatePaymentStatusUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public UpdatePaymentStatusUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static UpdatePaymentStatusUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new UpdatePaymentStatusUseCase_Factory(paymentRepositoryProvider);
  }

  public static UpdatePaymentStatusUseCase newInstance(PaymentRepository paymentRepository) {
    return new UpdatePaymentStatusUseCase(paymentRepository);
  }
}
