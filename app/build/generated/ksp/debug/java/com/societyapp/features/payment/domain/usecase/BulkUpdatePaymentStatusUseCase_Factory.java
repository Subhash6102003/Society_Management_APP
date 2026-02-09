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
public final class BulkUpdatePaymentStatusUseCase_Factory implements Factory<BulkUpdatePaymentStatusUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public BulkUpdatePaymentStatusUseCase_Factory(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public BulkUpdatePaymentStatusUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static BulkUpdatePaymentStatusUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new BulkUpdatePaymentStatusUseCase_Factory(paymentRepositoryProvider);
  }

  public static BulkUpdatePaymentStatusUseCase newInstance(PaymentRepository paymentRepository) {
    return new BulkUpdatePaymentStatusUseCase(paymentRepository);
  }
}
