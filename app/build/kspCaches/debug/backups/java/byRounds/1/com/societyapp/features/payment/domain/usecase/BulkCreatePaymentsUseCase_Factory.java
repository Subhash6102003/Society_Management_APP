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
public final class BulkCreatePaymentsUseCase_Factory implements Factory<BulkCreatePaymentsUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public BulkCreatePaymentsUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public BulkCreatePaymentsUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static BulkCreatePaymentsUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new BulkCreatePaymentsUseCase_Factory(paymentRepositoryProvider);
  }

  public static BulkCreatePaymentsUseCase newInstance(PaymentRepository paymentRepository) {
    return new BulkCreatePaymentsUseCase(paymentRepository);
  }
}
