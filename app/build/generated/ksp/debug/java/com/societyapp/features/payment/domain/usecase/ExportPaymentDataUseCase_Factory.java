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
public final class ExportPaymentDataUseCase_Factory implements Factory<ExportPaymentDataUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public ExportPaymentDataUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public ExportPaymentDataUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static ExportPaymentDataUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new ExportPaymentDataUseCase_Factory(paymentRepositoryProvider);
  }

  public static ExportPaymentDataUseCase newInstance(PaymentRepository paymentRepository) {
    return new ExportPaymentDataUseCase(paymentRepository);
  }
}
